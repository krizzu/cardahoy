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

import com.google.mlkit.vision.barcode.common.Barcode as MLBarcode
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.domain.model.BarcodeType

internal fun MLBarcode.toBarcode(): Barcode? {
    var value = this.rawValue ?: return null
    val displayValue = value

    val format =
        when (this.format) {
            MLBarcode.FORMAT_CODE_128 -> BarcodeType.CODE_128
            MLBarcode.FORMAT_CODE_39 -> BarcodeType.CODE_39
            MLBarcode.FORMAT_QR_CODE -> BarcodeType.QR_CODE
            MLBarcode.FORMAT_EAN_13 -> BarcodeType.EAN_13
            MLBarcode.FORMAT_UPC_A -> BarcodeType.UPC_A
            else -> null
        } ?: return null

    value =
        if (format === BarcodeType.CODE_128 && value.startsWith("]C1")) {
            /**
             * ]C1 is a GS1 Application Identifier (AI) header added by the scanner, indicating
             * GS1-128 format. This means, the barcode is used in business, such as retail (product)
             * or healthcare. Keep the display value as is, but do not encode the FNC1
             */
            value.removePrefix("]C1")
        } else if (format === BarcodeType.UPC_A && value.startsWith("0")) {
            // special case for upc - we need to keep the value without leading 0
            // because qrrose (drawing library) adds an extra "0" to the front of it
            // https://github.com/alexzhirkevich/qrose/blob/main/qrose-oned/src/commonMain/kotlin/io/github/alexzhirkevich/qrose/oned/CodeUPCAEncoder.kt#L4
            value.substring(startIndex = 1)
        } else {
            value
        }

    return Barcode(type = format, value = value, displayValue = this.displayValue ?: displayValue)
}
