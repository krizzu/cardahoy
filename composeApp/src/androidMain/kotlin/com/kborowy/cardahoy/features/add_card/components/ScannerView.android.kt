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

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.error_barcode_not_found_in_file
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.kborowy.cardahoy.domain.model.Barcode
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalPermissionsApi::class)
@Composable
actual fun ScannerView(
    onScanBarcode: (Barcode) -> Unit,
    onError: (String) -> Unit,
    modifier: Modifier,
) {

    val errorMessage = stringResource(Res.string.error_barcode_not_found_in_file)

    fun onScan(barcodes: List<Barcode>) {
        if (barcodes.isNotEmpty()) {
            onScanBarcode(barcodes.first())
        } else {
            onError(errorMessage)
        }
    }

    CameraView(onBarcodeFound = ::onScan, modifier = modifier)
}
