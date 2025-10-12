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
import androidx.compose.runtime.rememberCoroutineScope
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.error_cannot_select_file
import com.mohamedrejeb.calf.io.KmpFile
import com.mohamedrejeb.calf.picker.FilePickerFileType
import com.mohamedrejeb.calf.picker.FilePickerSelectionMode
import com.mohamedrejeb.calf.picker.rememberFilePickerLauncher
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString

@Composable
actual fun rememberFilePicker(
    onFilePick: (KmpFile) -> Unit,
    onError: (String) -> Unit,
): PickerLaunch {
    val scope = rememberCoroutineScope()
    val picker =
        rememberFilePickerLauncher(
            type = FilePickerFileType.Image,
            selectionMode = FilePickerSelectionMode.Single,
            onResult = { files ->
                scope.launch {
                    val file = files.firstOrNull()

                    if (file == null) {
                        onError(getString(Res.string.error_cannot_select_file))
                        return@launch
                    }

                    onFilePick(file)
                }
            },
        )

    return PickerLaunch(launch = picker::launch)
}
