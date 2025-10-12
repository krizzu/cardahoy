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
import androidx.compose.runtime.remember
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.PermissionStatus
import com.google.accompanist.permissions.rememberPermissionState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
actual fun rememberCameraPermissions(): CameraPermissions {
    val cameraPermissionState = rememberPermissionState(android.Manifest.permission.CAMERA)

    val permissions =
        remember(cameraPermissionState.status) {
            object : CameraPermissions {
                override val granted: Boolean
                    get() = cameraPermissionState.status == PermissionStatus.Granted

                override fun request() {
                    cameraPermissionState.launchPermissionRequest()
                }
            }
        }

    return permissions
}
