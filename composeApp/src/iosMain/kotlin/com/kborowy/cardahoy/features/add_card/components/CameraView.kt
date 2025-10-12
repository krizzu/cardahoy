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

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.viewinterop.UIKitView
import com.kborowy.cardahoy.domain.model.Barcode
import kotlinx.cinterop.ExperimentalForeignApi
import platform.AVFoundation.AVCaptureVideoPreviewLayer
import platform.AVFoundation.AVLayerVideoGravityResizeAspectFill
import platform.CoreGraphics.CGRectMake
import platform.UIKit.UIView

/**
 * this works, but is not used. There should be a "session stop" when view moves out of the
 * composition
 */
@OptIn(ExperimentalForeignApi::class)
@Composable
@Deprecated("Replaced with native implementation")
fun NativeCameraView(onBarcodeFound: (Barcode) -> Unit, modifier: Modifier = Modifier) {

    var cameraSize by remember { mutableStateOf(IntSize.Zero) }

    val cameraSession = remember { CameraWithFrameProcessor(onBarcodeFound) }

    when (val session = cameraSession.session) {
        null -> {
            Box(modifier.background(Color.Black), contentAlignment = Alignment.Center) {
                Text("Camera could not be started", color = Color.White)
            }
        }
        else -> {
            val cameraPreviewLayer =
                remember(session) { AVCaptureVideoPreviewLayer(session = session) }

            UIKitView(
                modifier =
                    modifier.onSizeChanged { newSize ->
                        println("new size: ${newSize}")
                        cameraSize = newSize
                    },
                factory = {
                    val container = UIView()
                    container.setFrame(
                        CGRectMake(
                            x = 0.0,
                            y = 0.0,
                            width = cameraSize.width.toDouble(),
                            height = cameraSize.height.toDouble(),
                        )
                    )
                    // rounded corner comes via modifier, but for some reason it does not get
                    // applied
                    // so here it is, ios way
                    container.layer.setCornerRadius(32.0)
                    container.layer.setMasksToBounds(true)
                    container.layer.addSublayer(cameraPreviewLayer)
                    cameraPreviewLayer.videoGravity = AVLayerVideoGravityResizeAspectFill
                    cameraPreviewLayer.frame = container.frame

                    cameraSession.runSession()

                    container
                },
                update = {
                    // it is important to update the size of a frame of camera view
                    // so that it always takes as much as allowed
                    it.setFrame(
                        CGRectMake(
                            x = 0.0,
                            y = 0.0,
                            width = cameraSize.width.toDouble(),
                            height = cameraSize.height.toDouble(),
                        )
                    )
                    cameraPreviewLayer.frame = it.frame
                },
                onReset = {
                    println("on reset called")
                    cameraSession.stopSession()
                },
            )
        }
    }
}
