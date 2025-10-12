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

import androidx.camera.core.CameraSelector.DEFAULT_BACK_CAMERA
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.core.SurfaceRequest
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.lifecycle.awaitInstance
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.google.mlkit.vision.barcode.common.Barcode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.asExecutor
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.launch

@Composable
fun rememberCameraSurface(
    onBarcodes: (List<Barcode>) -> Unit,
    lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current,
): SurfaceRequest? {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var surfaceRequest by remember { mutableStateOf<SurfaceRequest?>(null) }
    val cameraPreviewUseCase = remember {
        Preview.Builder().build().apply {
            setSurfaceProvider { newSurface -> surfaceRequest = newSurface }
        }
    }

    DisposableEffect(onBarcodes, lifecycleOwner) {
        val job =
            scope.launch {
                val processCameraProvider = ProcessCameraProvider.awaitInstance(context)
                val imageAnalysisUseCase =
                    ImageAnalysis.Builder()
                        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                        .build()
                        .apply {
                            this.setAnalyzer(
                                Dispatchers.IO.asExecutor(),
                                BarcodeAnalyzer(onBarcodes),
                            )
                        }
                processCameraProvider.bindToLifecycle(
                    lifecycleOwner,
                    DEFAULT_BACK_CAMERA,
                    cameraPreviewUseCase,
                    imageAnalysisUseCase,
                )
                try {
                    awaitCancellation()
                } finally {
                    processCameraProvider.unbindAll()
                }
            }

        onDispose { job.cancel() }
    }

    return surfaceRequest
}
