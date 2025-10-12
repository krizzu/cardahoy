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
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import platform.AVFoundation.AVAuthorizationStatusAuthorized
import platform.AVFoundation.AVAuthorizationStatusDenied
import platform.AVFoundation.AVAuthorizationStatusRestricted
import platform.AVFoundation.AVCaptureDevice
import platform.AVFoundation.AVMediaTypeVideo
import platform.AVFoundation.authorizationStatusForMediaType
import platform.AVFoundation.requestAccessForMediaType

@Stable
class IosCameraPermission : CameraPermissions {

    override var granted by mutableStateOf(getCameraState() == IosCameraPermissionState.Granted)

    override fun request() {
        AVCaptureDevice.requestAccessForMediaType(AVMediaTypeVideo) {
            granted = getCameraState() == IosCameraPermissionState.Granted
        }
    }
}

private fun getCameraState(): IosCameraPermissionState {
    val status = AVCaptureDevice.authorizationStatusForMediaType(AVMediaTypeVideo)

    return when (status) {
        AVAuthorizationStatusDenied -> IosCameraPermissionState.Denied
        AVAuthorizationStatusAuthorized -> IosCameraPermissionState.Granted
        AVAuthorizationStatusRestricted -> IosCameraPermissionState.Blocked
        else -> IosCameraPermissionState.Unknown
    }
}

private enum class IosCameraPermissionState {
    Unknown,
    Granted,
    Denied,
    Blocked
}

@Composable
actual fun rememberCameraPermissions(): CameraPermissions {
    return remember { IosCameraPermission() }
}
