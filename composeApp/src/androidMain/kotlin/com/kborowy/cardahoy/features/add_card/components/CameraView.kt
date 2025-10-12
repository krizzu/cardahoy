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

import androidx.camera.compose.CameraXViewfinder
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.google.mlkit.vision.barcode.common.Barcode as MLBarcode
import com.kborowy.cardahoy.components.loading.LoadingIconAnim
import com.kborowy.cardahoy.core.toBarcode
import com.kborowy.cardahoy.domain.model.Barcode

@Composable
fun CameraView(onBarcodeFound: (List<Barcode>) -> Unit, modifier: Modifier = Modifier) {
    fun onBarcode(barcode: List<MLBarcode>) {
        onBarcodeFound(barcode.mapNotNull(MLBarcode::toBarcode))
    }

    val surface = rememberCameraSurface(::onBarcode)

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        if (surface != null) {
            CameraXViewfinder(surface)
        } else {
            LoadingIconAnim()
        }
    }
}
