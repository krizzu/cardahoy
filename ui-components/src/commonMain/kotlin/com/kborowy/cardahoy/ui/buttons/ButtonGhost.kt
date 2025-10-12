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
package com.kborowy.cardahoy.ui.buttons

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Radius

@Composable
fun ButtonGhost(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    disabled: Boolean = false,
    color: Color = Colors.secondaryForeground,
    backgroundColor: Color = Colors.background,
    icon: ImageVector? = null,
    borderWidth: Dp = 2.dp,
) {
    ButtonBase(
        text = text,
        onClick = onClick,
        modifier = modifier,
        radius = Radius.M,
        disabled = disabled,
        backgroundColor = backgroundColor,
        borderColor = Colors.input,
        borderWidth = borderWidth,
        backgroundColorDisabled = Colors.background.copy(alpha = 0.5f),
        textColor = color,
        textColorDisabled = color.copy(0.5f),
        icon = icon,
    )
}
