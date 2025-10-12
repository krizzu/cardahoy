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
import androidx.compose.ui.viewinterop.UIKitViewController
import com.kborowy.cardahoy.NativeViewFactory
import com.kborowy.cardahoy.domain.model.Barcode
import org.koin.compose.koinInject

@Composable
actual fun ScannerView(
    onScanBarcode: (Barcode) -> Unit,
    onError: (String) -> Unit,
    modifier: Modifier,
) {
    val viewFactory = koinInject<NativeViewFactory>()

    UIKitViewController(
        modifier = modifier,
        factory = { viewFactory.createCameraView(onScanBarcode, onError) },
    )
}
