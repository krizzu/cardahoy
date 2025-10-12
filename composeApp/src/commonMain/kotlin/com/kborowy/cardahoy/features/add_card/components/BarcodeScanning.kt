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

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.scan_barcode_hint
import cardahoy.composeapp.generated.resources.try_again
import com.kborowy.cardahoy.core.log.rememberLogger
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.buttons.ButtonLink
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.resources.stringResource

@Composable
fun BarcodeScanning(onScanComplete: (Barcode) -> Unit, modifier: Modifier = Modifier) {

    val permission = rememberCameraPermissions()
    var error by remember { mutableStateOf<String?>(null) }
    val log = rememberLogger("BarcodeScanner")

    LaunchedEffect(permission.granted) {
        if (permission.granted) {
            log.i { "Camera permissions granted" }
        } else {
            log.i { "Camera permissions required" }
        }
    }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        if (!permission.granted) {
            CameraPermissions(permission)
        } else {
            Spacer(modifier = Modifier.height(Spacing.l))

            if (error == null) {
                ScannerView(
                    onScanBarcode = {
                        log.i { "Scanned barcode successfully " }
                        onScanComplete(it)
                    },
                    onError = {
                        error = it
                        log.e { "Error scanning barcode: $it" }
                    },
                    modifier = Modifier.fillMaxWidth().aspectRatio(4 / 3f),
                )
            } else {
                Column {
                    Body(text = error!!, color = Colors.destructive, size = TextSize.Large)
                    Spacer(modifier = Modifier.height(Spacing.s))
                    ButtonLink(
                        text = stringResource(Res.string.try_again),
                        onClick = { error = null },
                    )
                }
            }
            Spacer(modifier = Modifier.height(Spacing.l))

            Body(stringResource(Res.string.scan_barcode_hint), align = TextAlign.Center)
        }
    }
}
