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

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.camera_scan
import cardahoy.composeapp.generated.resources.file_selection
import cardahoy.composeapp.generated.resources.select_image
import com.composables.icons.lucide.Camera
import com.composables.icons.lucide.File
import com.composables.icons.lucide.Lucide
import com.composeunstyled.*
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.features.add_card.components.BarcodeScanning
import com.kborowy.cardahoy.features.add_card.components.file_picker.FilePicker
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.TextSize
import com.kborowy.cardahoy.theme.m
import com.kborowy.cardahoy.ui.buttons.ButtonPrimary
import com.kborowy.cardahoy.ui.segment_control.SegmentControl
import com.kborowy.cardahoy.ui.segment_control.SegmentTab
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.resources.stringResource

enum class Tabs(val key: String) {
    Camera(key = "camera"),
    File(key = "file"),
}

@Composable
fun AddCardContent(onBarcodeSelected: (Barcode) -> Unit, modifier: Modifier = Modifier) {
    val tabState =
        rememberTabGroupState(
            selectedTab = Tabs.entries.first().key,
            orderedTabs = Tabs.entries.map { it.key },
        )

    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(tabState.selectedTab) {
        // clear error message when changing tabs
        errorMessage = null
    }

    Column(modifier = modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        TabGroup(state = tabState) {
            TabList(
                modifier = Modifier.height(IntrinsicSize.Min).fillMaxWidth().wrapContentWidth()
            ) {
                SegmentControl {
                    Tab(key = Tabs.Camera.key) {
                        SegmentTab(
                            icon = Lucide.Camera,
                            active = tabState.selectedTab == Tabs.Camera.key,
                            title = stringResource(Res.string.camera_scan),
                            onClick = { tabState.selectedTab = Tabs.Camera.key },
                        )
                    }

                    Tab(key = Tabs.File.key) {
                        SegmentTab(
                            icon = Lucide.File,
                            title = stringResource(Res.string.file_selection),
                            active = tabState.selectedTab == Tabs.File.key,
                            onClick = { tabState.selectedTab = Tabs.File.key },
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(Spacing.m))

            if (errorMessage != null) {
                ErrorBox(
                    message = errorMessage!!,
                    onRetry = { errorMessage = null },
                    modifier = Modifier.fillMaxWidth().requiredSize(250.dp),
                )
            } else {

                TabPanel(key = Tabs.Camera.key) {
                    BarcodeScanning(
                        onScanComplete = onBarcodeSelected,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
                TabPanel(key = Tabs.File.key) {
                    FilePicker(
                        modifier = Modifier.fillMaxWidth(),
                        onBarcodeFileSelected = onBarcodeSelected,
                        onError = { errorMessage = it },
                    )
                }
            }
        }
    }
}

@Composable
private fun ErrorBox(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Body(
            modifier = Modifier.fillMaxWidth(),
            text = message,
            size = TextSize.Large,
            align = TextAlign.Center,
            color = Colors.destructive,
        )
        Spacer(modifier = Modifier.height(Spacing.m))
        ButtonPrimary(
            text = stringResource(Res.string.select_image),
            modifier = Modifier.fillMaxWidth(),
            onClick = onRetry,
        )
    }
}
