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
package com.kborowy.cardahoy.features.add_card.components.file_picker

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.error_barcode_not_found_in_file
import cardahoy.composeapp.generated.resources.select_image
import com.composables.icons.lucide.ImagePlus
import com.composables.icons.lucide.Lucide
import com.kborowy.cardahoy.components.IconImage
import com.kborowy.cardahoy.core.log.rememberLogger
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.features.add_card.components.barcode_reader.rememberBarcodeReader
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.Body
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun FilePicker(
    modifier: Modifier = Modifier,
    onBarcodeFileSelected: (Barcode) -> Unit,
    onError: (String) -> Unit,
) {
    val log = rememberLogger("FilePicker")
    val scope = rememberCoroutineScope()
    val reader = rememberBarcodeReader()
    val filePicker =
        rememberFilePicker(
            onError = onError,
            onFilePick = { file ->
                scope.launch {
                    log.i { "File selected, performing scan" }
                    val barcode = reader.readBarcode(file)
                    if (barcode == null) {
                        onError(getString(Res.string.error_barcode_not_found_in_file))
                        return@launch
                    }

                    onBarcodeFileSelected(barcode)
                }
            },
        )

    Column(modifier = modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            ImagePickTemplate(
                modifier =
                    Modifier.clickable(onClick = { filePicker.launch() })
                        .fillMaxWidth(0.7f)
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(Radius.m))
            )
        }

        Spacer(modifier = Modifier.height(Spacing.m))

        Body(
            text = stringResource(Res.string.select_image),
            align = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun ImagePickTemplate(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.background(Colors.secondary).padding(Spacing.l),
        contentAlignment = Alignment.Center,
    ) {
        IconImage(iconVector = Lucide.ImagePlus, color = Colors.secondaryForeground)
    }
}

@Preview
@Composable
private fun FilePickerPreview() {
    Box(modifier = Modifier.fillMaxSize().background(Color.White).padding(32.dp)) {
        FilePicker(onBarcodeFileSelected = {}, onError = {})
    }
}
