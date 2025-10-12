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
package com.kborowy.cardahoy.features.add_card

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.add_card
import com.kborowy.cardahoy.components.NavHeader
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.theme.Colors
import org.jetbrains.compose.resources.stringResource

@Composable
fun AddCardScreen(navigateToModify: (Barcode) -> Unit, navigateBack: () -> Unit) {
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            NavHeader(title = stringResource(Res.string.add_card), backAction = navigateBack)
        },
        backgroundColor = Colors.background,
    ) { padding ->
        AddCardContent(onBarcodeSelected = navigateToModify, modifier = Modifier.padding(padding))
    }
}
