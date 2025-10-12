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

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.composeunstyled.Button
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.TextBase

@Composable
internal fun ButtonBase(
    text: String,
    onClick: () -> Unit,
    radius: Radius,
    backgroundColor: Color,
    backgroundColorDisabled: Color,
    textColor: Color,
    textColorDisabled: Color,
    textSize: TextSize = TextSize.Regular,
    disabled: Boolean,
    modifier: Modifier = Modifier,
    textDecoration: TextDecoration = TextDecoration.None,
    icon: ImageVector? = null,
    iconColor: Color = textColor,
    iconSize: Dp = 16.dp,
    borderColor: Color = Color.Unspecified,
    borderWidth: Dp = 0.dp,
    contentPadding: PaddingValues = PaddingValues(horizontal = Spacing.m),
) {

    Button(
        onClick = onClick,
        modifier = modifier.sizeIn(minHeight = 40.dp),
        backgroundColor = if (disabled) backgroundColorDisabled else backgroundColor,
        enabled = !disabled,
        contentPadding = contentPadding,
        borderColor = borderColor,
        borderWidth = borderWidth,
        shape = RoundedCornerShape(size = radius.value),
        content = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) {
                    Image(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(iconSize),
                        colorFilter =
                            ColorFilter.tint(
                                color = if (disabled) textColorDisabled else iconColor
                            ),
                    )
                    Spacer(modifier = Modifier.width(Spacing.xs))
                }

                TextBase(
                    text = text,
                    weight = FontWeight.Normal,
                    size = textSize.size,
                    lineHeight = textSize.lineHeight,
                    align = TextAlign.Center,
                    color = if (disabled) textColorDisabled else textColor,
                    decoration = textDecoration,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1
                )
            }
        },
    )
}
