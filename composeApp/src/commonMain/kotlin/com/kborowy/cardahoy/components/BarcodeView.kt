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
package com.kborowy.cardahoy.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.domain.model.BarcodeType
import com.kborowy.cardahoy.theme.Radius
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.m
import com.kborowy.cardahoy.theme.s
import com.kborowy.cardahoy.ui.typography.Body
import io.github.alexzhirkevich.qrose.oned.BarcodeType as QRoseBarcode
import io.github.alexzhirkevich.qrose.oned.rememberBarcodePainter
import io.github.alexzhirkevich.qrose.rememberQrCodePainter
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun BarcodeView(
    barcode: Barcode,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(vertical = Spacing.m, horizontal = Spacing.s),
) {
    val barcodeImage =
        if (barcode.type == BarcodeType.QR_CODE) rememberQrCodePainter(data = barcode.value)
        else rememberBarcodePainter(barcode.value, barcode.type.toQroseBarcode())

    Column(
        modifier =
            modifier
                .clip(RoundedCornerShape(Radius.m))
                .background(Color.White)
                .padding(contentPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (barcode.type == BarcodeType.QR_CODE) {
            Image(
                painter = barcodeImage,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier =
                    Modifier.sizeIn(
                        minHeight = 200.dp,
                        minWidth = 200.dp,
                        maxWidth = 300.dp,
                        maxHeight = 300.dp,
                    ),
            )
        } else {
            Image(
                painter = barcodeImage,
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier.fillMaxWidth(),
            )
            Body(text = barcode.displayValue, color = Color.Black, monospaced = true)
        }
    }
}

@Preview
@Composable
private fun PreviewBarcodeView() {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        BarcodeView(barcode = Barcode(type = BarcodeType.CODE_128, value = "hello world"))
        BarcodeView(
            barcode = Barcode(type = BarcodeType.QR_CODE, value = "https://www.testable.com")
        )
    }
}

private fun BarcodeType.toQroseBarcode(): QRoseBarcode {
    return when (this) {
        BarcodeType.CODE_128 -> QRoseBarcode.Code128
        BarcodeType.CODE_39 -> QRoseBarcode.Code39
        BarcodeType.UPC_A -> QRoseBarcode.UPCA
        BarcodeType.EAN_13 -> QRoseBarcode.EAN13
        else -> error("Unsupported type: $this")
    }
}
