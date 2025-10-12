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
package com.kborowy.cardahoy.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.Body
import com.kborowy.colorpicker.KolorPicker
import com.kborowy.colorpicker.components.HueSliderThumbConfig
import com.kborowy.colorpicker.components.PickerThumbConfig
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ColorSelector(
    selected: Color,
    onSelect: (Color) -> Unit,
    modifier: Modifier = Modifier,
    colorSize: Dp = 24.dp,
) {
    var visible by remember { mutableStateOf(false) }

    Row(
        modifier =
            modifier
                .border(width = 2.dp, color = Colors.border, shape = RoundedCornerShape(Radius.m))
                .clip(shape = RoundedCornerShape(Radius.m))
                .clickable { visible = true }
                .background(color = Colors.card)
                .padding(vertical = Spacing.s, horizontal = Spacing.m),
        horizontalArrangement = Arrangement.spacedBy(Spacing.s),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier =
                Modifier.size(colorSize)
                    .border(
                        color = Colors.border,
                        width = 1.dp,
                        shape = RoundedCornerShape(Radius.m),
                    )
                    .clip(shape = RoundedCornerShape(Radius.m))
                    .background(selected)
        )
        Body(text = selected.hexCode.uppercase(), monospaced = true, size = TextSize.Large)

        if (visible) {
            Popup(
                popupPositionProvider = CustomPopupPositionProvider(),
                onDismissRequest = { visible = false },
            ) {
                Box(
                    modifier =
                        Modifier.clip(RoundedCornerShape(Radius.m))
                            .border(
                                width = 1.dp,
                                color = Colors.border,
                                shape = RoundedCornerShape(Radius.m),
                            )
                            .background(Colors.card)
                            .padding(Spacing.s)
                ) {
                    KolorPicker(
                        modifier = Modifier.width(300.dp).height(250.dp),
                        initialColor = selected,
                        onColorSelected = onSelect,
                        pickerThumbConfig = PickerThumbConfig.Default.copy(size = 12.dp),
                        hueSliderConfig =
                            HueSliderThumbConfig.Default.copy(
                                color = Colors.cardForeground,
                                height = 16.dp,
                            ),
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun ColorSelectorPreview() {
    ColorSelector(selected = Color.Red, onSelect = {})
}

private val Color.hexCode: String
    inline get() {
        val r: Int = (red * 255).toInt()
        val g: Int = (green * 255).toInt()
        val b: Int = (blue * 255).toInt()
        return "#" + r.hex + g.hex + b.hex
    }
private val Int.hex
    get() = this.toString(16).padStart(2, '0')

// based on
// https://github.com/JetBrains/compose-multiplatform-core/blob/e62838f496d592c019a3539669a9fbfd33928121/compose/material/material/src/commonMain/kotlin/androidx/compose/material/Menu.kt
private class CustomPopupPositionProvider : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
    ): IntOffset {
        val toRight = anchorBounds.left
        val toLeft = anchorBounds.right - popupContentSize.width
        val toDisplayRight = windowSize.width - popupContentSize.width
        val toDisplayLeft = 0
        val x =
            if (layoutDirection == LayoutDirection.Ltr) {
                    sequenceOf(
                        toRight,
                        toLeft,
                        // If the anchor gets outside of the window on the left, we want to position
                        // toDisplayLeft for proximity to the anchor. Otherwise, toDisplayRight.
                        if (anchorBounds.left >= 0) toDisplayRight else toDisplayLeft,
                    )
                } else {
                    sequenceOf(
                        toLeft,
                        toRight,
                        // If the anchor gets outside of the window on the right, we want to
                        // position
                        // toDisplayRight for proximity to the anchor. Otherwise, toDisplayLeft.
                        if (anchorBounds.right <= windowSize.width) toDisplayLeft
                        else toDisplayRight,
                    )
                }
                .firstOrNull { it >= 0 && it + popupContentSize.width <= windowSize.width }
                ?: toLeft

        // Compute vertical position.
        val toBottom = maxOf(anchorBounds.bottom, anchorBounds.bottom)
        val toTop = anchorBounds.top - popupContentSize.height
        val toCenter = anchorBounds.top - popupContentSize.height / 2
        val toDisplayBottom = windowSize.height - popupContentSize.height
        val y =
            sequenceOf(toBottom, toTop, toCenter, toDisplayBottom).firstOrNull {
                it + popupContentSize.height <= windowSize.height
            } ?: toTop

        return IntOffset(x, y)
    }
}
