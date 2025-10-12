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
@file:Suppress("MISSING_DEPENDENCY_CLASS_IN_EXPRESSION_TYPE")

package com.kborowy.cardahoy.core

import co.touchlab.kermit.Logger
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.domain.model.BarcodeType
import com.mohamedrejeb.calf.io.KmpFile
import kotlinx.cinterop.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import platform.Foundation.NSData
import platform.Foundation.NSError
import platform.Foundation.create
import platform.Vision.*

class BarcodeReaderIos() : BarcodeReader {
    private val log = Logger.withTag("BarcodeReaderIos")

    private val request =
        VNDetectBarcodesRequest().apply {
            setSymbologies(
                listOf(
                    VNBarcodeSymbologyQR,
                    VNBarcodeSymbologyCode128,
                    VNBarcodeSymbologyCode39,
                    VNBarcodeSymbologyPDF417,

                    /** Why this here? See below VNBarcodeSymbology.toBarcodeType call */
                    VNBarcodeSymbologyEAN13,
                )
            )
        }

    @OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
    override suspend fun readBarcode(file: KmpFile): Barcode? = coroutineScope {
        log.i { "Selected file ${file.url}" }
        val data = NSData.create(contentsOfURL = file.url)

        if (data == null) {
            log.w { "Could not read data from a file" }
            return@coroutineScope null
        }
        val handler = VNImageRequestHandler(data = data, options = mapOf<Any?, Any>())
        performBarcodeRead(handler)
    }

    @OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
    private suspend fun performBarcodeRead(handler: VNImageRequestHandler): Barcode? =
        withContext(Dispatchers.IO) {
            memScoped {
                val err = alloc<ObjCObjectVar<NSError?>>()
                log.i { "performing barcode detection" }
                handler.performRequests(listOf(request), error = err.ptr)

                val error = err.value
                if (error != null) {
                    // log error
                    log.e("Error while performing a request: ${error.localizedDescription}")
                    return@withContext null
                }

                val result = request.results?.firstOrNull()
                if (result == null) {
                    log.i { "No barcode founds after results" }
                    return@withContext null
                }

                val barcode = (result as VNBarcodeObservation).toBarcode()
                if (barcode == null) {
                    log.i {
                        "Results found, but no supported barcode detected (detected=${result.symbology})"
                    }
                    return@withContext null
                }

                log.i { "Found barcode: ${barcode}" }
                return@withContext barcode
            }
        }

    override fun cleanUp() {}
}

private fun VNBarcodeObservation.toBarcode(): Barcode? {
    var value = this.payloadStringValue ?: return null
    val displayValue = value
    val type = this.symbology.toBarcodeType(value) ?: return null

    // special case for upc - we need to keep the value without leading 0
    // because qrrose (drawing library) adds an extra "0" to the front of it
    // https://github.com/alexzhirkevich/qrose/blob/main/qrose-oned/src/commonMain/kotlin/io/github/alexzhirkevich/qrose/oned/CodeUPCAEncoder.kt#L4
    if (type == BarcodeType.UPC_A && value.startsWith("0")) {
        value = value.substring(startIndex = 1)
    }

    return Barcode(type = type, value = value, displayValue = displayValue)
}

private fun VNBarcodeSymbology.toBarcodeType(value: String): BarcodeType? {
    when (this) {
        VNBarcodeSymbologyQR -> return BarcodeType.QR_CODE
        VNBarcodeSymbologyCode39 -> return BarcodeType.CODE_39
        VNBarcodeSymbologyCode128 -> return BarcodeType.CODE_128
        /**
         * According to the documentation, "UPC-A is a formal subset of EAN-13. A decoded UPC-A
         * barcode is output as AVMetadataObjectTypeEAN13Code with a leading zero in the
         * stringValue."
         * https://developer.apple.com/library/archive/technotes/tn2325/_index.html#//apple_ref/doc/uid/DTS40013824-CH1-IS_UPC_A_SUPPORTED_
         * So that means, if prefix is "0", then it is UPC-A
         */
        VNBarcodeSymbologyEAN13 -> {
            if (value.startsWith("0")) {
                return BarcodeType.UPC_A
            }
            return null
        }
        else -> return null
    }
}
