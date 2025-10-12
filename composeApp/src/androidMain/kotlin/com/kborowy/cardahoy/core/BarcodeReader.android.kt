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
package com.kborowy.cardahoy.core

import android.content.Context
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode as MLBarcode
import com.google.mlkit.vision.common.InputImage
import com.kborowy.cardahoy.core.log.Logz
import com.kborowy.cardahoy.domain.model.Barcode
import com.mohamedrejeb.calf.io.KmpFile
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

class BarcodeReaderAndroid(private val ctx: Context) : BarcodeReader {
    private val log = Logz("BarcodeReaderAndroid")

    private val scanner by lazy {
        val options =
            BarcodeScannerOptions.Builder()
                .setBarcodeFormats(
                    MLBarcode.FORMAT_CODE_128,
                    MLBarcode.FORMAT_CODE_39,
                    MLBarcode.FORMAT_QR_CODE,
                    MLBarcode.FORMAT_PDF417,
                    MLBarcode.FORMAT_EAN_13,
                    MLBarcode.FORMAT_UPC_A,
                )
                .build()

        BarcodeScanning.getClient(options)
    }

    override suspend fun readBarcode(file: KmpFile): Barcode? {
        val input = InputImage.fromFilePath(ctx, file.uri)
        return processImage(input)
    }

    private suspend fun processImage(image: InputImage): Barcode? {
        try {
            val result: List<MLBarcode>? = scanner.process(image).await()

            val mlbarcode = result?.firstOrNull()
            if (mlbarcode == null) {
                log.i { "No barcode found in results" }
                return null
            }

            val found = mlbarcode.toBarcode()
            if (found == null) {
                log.i { "Barcode found, but not supported by the app" }
                return null
            }

            return found
        } catch (cancel: CancellationException) {
            log.i { "scan cancelled" }
            throw cancel
        } catch (e: Exception) {
            log.e("Error processing the image", e)
            return null
        }
    }

    override fun cleanUp() {
        scanner.close()
    }
}
