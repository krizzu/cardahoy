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

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.uikit.LocalUIViewController
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.error_cannot_select_file
import com.kborowy.cardahoy.NativeServiceFactory
import com.kborowy.cardahoy.core.log.rememberLogger
import com.mohamedrejeb.calf.io.KmpFile
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.koin.compose.koinInject

@Composable
actual fun rememberFilePicker(
    onFilePick: (KmpFile) -> Unit,
    onError: (String) -> Unit,
): PickerLaunch {
    val vc = LocalUIViewController.current
    val log = rememberLogger("rememberFilePickerIos")
    val factory = koinInject<NativeServiceFactory>()
    val picker = remember(vc, onFilePick, onError, factory) { factory.createImagePicker(vc) }
    val scope = rememberCoroutineScope()

    return PickerLaunch(
        launch = {
            scope.launch {
                val error = getString(Res.string.error_cannot_select_file)
                picker.pickImage { url ->
                    if (url == null) {
                        log.e("URL from picker is null")
                        onError(error)
                    } else {
                        log.i { "Picked file" }
                        onFilePick(KmpFile(url = url))
                    }
                }
            }
        }
    )
}
