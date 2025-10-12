/*
 * Copyright 2025 Krzysztof Borowy
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.kborowy.cardahoy.features.add_card.components

import co.touchlab.kermit.Logger
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.domain.model.BarcodeType
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ObjCSignatureOverride
import platform.AVFoundation.*
import platform.CoreMedia.CMSampleBufferGetImageBuffer
import platform.CoreMedia.CMSampleBufferRef
import platform.CoreVideo.kCVPixelBufferPixelFormatTypeKey
import platform.CoreVideo.kCVPixelFormatType_32BGRA
import platform.Foundation.NSNumber
import platform.Vision.*
import platform.darwin.NSObject
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import platform.darwin.dispatch_queue_create

/**
 * This works, but native implementation is used instead. This has issues relating to not retaining
 * VNDetectBarcodesRequest and stopping preview after few seconds
 */
@Deprecated("Replaced with native implementation")
class CameraWithFrameProcessor(private val barcodeFound: (Barcode) -> Unit) :
    NSObject(), AVCaptureVideoDataOutputSampleBufferDelegateProtocol {
    private val cameraDispatchQueue = dispatch_queue_create("camera-queue", null)

    private var frame = 0
    private val detectionEveryFrame = 30
    var session: AVCaptureSession? = null
        private set

    init {
        this.session = prepareSession()
    }

    private fun onBarcodeFound(barcode: Barcode) {
        stopSession()
        dispatch_async(dispatch_get_main_queue()) { barcodeFound(barcode) }
    }

    fun runSession() {
        this.session?.run {
            dispatch_async(this@CameraWithFrameProcessor.cameraDispatchQueue) {
                this.startRunning()
            }
        }
    }

    fun stopSession() {
        this.session?.run { dispatch_async(dispatch_get_main_queue()) { this.stopRunning() } }
    }

    @OptIn(ExperimentalForeignApi::class)
    private fun prepareSession(): AVCaptureSession? {
        val device =
            AVCaptureDevice.devicesWithMediaType(AVMediaTypeVideo).firstOrNull { device ->
                (device as AVCaptureDevice).position == AVCaptureDevicePositionBack
            } as AVCaptureDevice?

        if (device == null) {
            println("No device for camera")
            return null
        }

        val input = AVCaptureDeviceInput(device, null)
        val output =
            AVCaptureVideoDataOutput().apply {
                setSampleBufferDelegate(this@CameraWithFrameProcessor, cameraDispatchQueue)
                setVideoSettings(
                    mapOf(kCVPixelBufferPixelFormatTypeKey to NSNumber(kCVPixelFormatType_32BGRA))
                )
                alwaysDiscardsLateVideoFrames = true
            }

        val session =
            AVCaptureSession().apply {
                beginConfiguration()
                sessionPreset = AVCaptureSessionPresetPhoto
            }

        if (!session.canAddInput(input)) {
            println("Cannot add input")
            return null
        }
        if (!session.canAddOutput(output)) {
            println("Cannot add output")
            return null
        }

        println("creating session")
        session.addInput(input)
        session.addOutput(output)
        session.commitConfiguration()
        return session
    }

    @OptIn(ExperimentalForeignApi::class)
    @ObjCSignatureOverride
    override fun captureOutput(
        output: AVCaptureOutput,
        didOutputSampleBuffer: CMSampleBufferRef?,
        fromConnection: AVCaptureConnection,
    ) {

        frame += 1
        if (frame % detectionEveryFrame != 0) {
            return
        }

        val pixelBuffer = CMSampleBufferGetImageBuffer(didOutputSampleBuffer) ?: return
        println("got buffer")
        val request = VNDetectBarcodesRequest()
        request.setSymbologies(
            listOf(
                VNBarcodeSymbologyQR,
                VNBarcodeSymbologyCode128,
                VNBarcodeSymbologyCode39,
                VNBarcodeSymbologyPDF417,
                VNBarcodeSymbologyEAN13,
            )
        )

        val handler =
            VNImageRequestHandler(cVPixelBuffer = pixelBuffer, options = mapOf<Any?, Any?>())

        try {
            println("performing request")
            handler.performRequests(listOf(request), null)
            val results =
                request.results()
                    ?: run {
                        println("results are null")
                        return
                    }
            if (results.isEmpty()) {
                println("no results")
                return
            }

            val barcode =
                (results as List<VNBarcodeObservation>).firstNotNullOfOrNull { result ->
                    val value =
                        result.payloadStringValue
                            ?: run {
                                println("No value for barcode")
                                return@firstNotNullOfOrNull null
                            }

                    val type =
                        result.symbology?.toBarcodeType(value)
                            ?: run {
                                println("No supported symbology")
                                return@firstNotNullOfOrNull null
                            }

                    Barcode(type = type, value = value, displayValue = value)
                }

            if (barcode != null) {
                println("Found barcode ${barcode}")
                onBarcodeFound(barcode)
            } else {
                println("barcode not found")
            }
        } catch (e: Exception) {
            Logger.e("error while performing request", e)
        }
    }
}

private fun VNBarcodeSymbology.toBarcodeType(barcodeValue: String): BarcodeType? =
    when (this) {
        VNBarcodeSymbologyQR -> BarcodeType.QR_CODE
        VNBarcodeSymbologyCode128 -> BarcodeType.CODE_128
        VNBarcodeSymbologyCode39 -> BarcodeType.CODE_39
        VNBarcodeSymbologyEAN13 -> {
            /**
             * According to the documentation, "UPC-A is a formal subset of EAN-13. A decoded UPC-A
             * barcode is output as AVMetadataObjectTypeEAN13Code with a leading zero in the
             * stringValue."
             * https://developer.apple.com/library/archive/technotes/tn2325/_index.html#//apple_ref/doc/uid/DTS40013824-CH1-IS_UPC_A_SUPPORTED_
             * So that means, if prefix is "0", then it is UPC-A
             */
            if (barcodeValue.startsWith("0")) {
                BarcodeType.UPC_A
            } else {
                BarcodeType.EAN_13
            }
        }
        else -> null
    }
