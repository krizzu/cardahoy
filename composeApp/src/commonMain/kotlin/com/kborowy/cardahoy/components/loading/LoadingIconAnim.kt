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
package com.kborowy.cardahoy.components.loading

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.ScanBarcode
import com.composables.icons.lucide.ScanQrCode
import com.kborowy.cardahoy.theme.Colors

@Composable
fun LoadingIconAnim(size: Dp = 30.dp, speedMs: Int = 800, color: Color = Colors.foreground) {
    val trans = rememberInfiniteTransition("rotation")
    val rotate by
        trans.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec =
                infiniteRepeatable(
                    animation = tween(durationMillis = speedMs, easing = LinearEasing)
                ),
        )

    Box(modifier = Modifier.size(size)) {
        Image(
            imageVector = Lucide.ScanBarcode,
            contentDescription = null,
            modifier =
                Modifier.size(size).graphicsLayer {
                    val effectiveAngle = rotate % 360
                    alpha = if (effectiveAngle < 90f || effectiveAngle > 270f) 1f else 0f
                    rotationY = rotate
                },
            colorFilter = ColorFilter.tint(color),
        )
        Image(
            imageVector = Lucide.ScanQrCode,
            contentDescription = null,
            modifier =
                Modifier.size(size).graphicsLayer {
                    val effectiveAngle = rotate % 360
                    alpha = if (effectiveAngle > 90f && effectiveAngle < 270f) 1f else 0f
                    rotationY = rotate - 180f
                },
            colorFilter = ColorFilter.tint(color),
        )
    }
}
