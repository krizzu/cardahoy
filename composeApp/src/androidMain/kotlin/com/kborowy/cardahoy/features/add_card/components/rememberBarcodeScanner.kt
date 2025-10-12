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

import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import co.touchlab.kermit.Logger
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage

class BarcodeAnalyzer(val onBarcodeFound: (List<Barcode>) -> Unit) : ImageAnalysis.Analyzer {
    private val log = Logger.withTag("BarcodeAnalyzerAndroid")
    private val options =
        BarcodeScannerOptions.Builder()
            .setBarcodeFormats(
                Barcode.FORMAT_CODE_128,
                Barcode.FORMAT_CODE_39,
                Barcode.FORMAT_QR_CODE,
                Barcode.FORMAT_PDF417,
                Barcode.FORMAT_EAN_13,
                Barcode.FORMAT_UPC_A,
            )
            .enableAllPotentialBarcodes()
            .build()
    private val scanner = BarcodeScanning.getClient(options)

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(image: ImageProxy) {
        image.use { imageProxy ->
            val imgToProcess = imageProxy.image ?: return
            scanner
                .process(
                    InputImage.fromMediaImage(imgToProcess, imageProxy.imageInfo.rotationDegrees)
                )
                .addOnCanceledListener { log.i("process cancelled") }
                .addOnSuccessListener { barcodesFound ->
                    val found: List<Barcode> = barcodesFound ?: return@addOnSuccessListener
                    if (found.isNotEmpty()) {
                        val barcodes = barcodesFound.filterNotNull()
                        log.i("found barcodes ${found.map { it.rawValue }.joinToString(",")}")
                        onBarcodeFound(barcodes)
                    }
                }
        }
    }
}
