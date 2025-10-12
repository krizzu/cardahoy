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
package com.kborowy.cardahoy.ui.typography

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.TextSize

@Composable
fun Body(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Colors.foreground,
    bold: Boolean = false,
    align: TextAlign = TextAlign.Start,
    monospaced: Boolean = false,
    size: TextSize = TextSize.Regular,
    decoration: TextDecoration = TextDecoration.None,
    overflow: TextOverflow = TextOverflow.Clip,
    maxLines: Int = Int.MAX_VALUE
) {
    TextBase(
        text = text,
        color = color,
        weight = if (bold) FontWeight.Bold else FontWeight.Normal,
        size = size.size,
        lineHeight = size.lineHeight,
        align = align,
        modifier = modifier,
        fontType = if (monospaced) FontType.Monospace else FontType.SansSerif,
        decoration = decoration,
        overflow = overflow,
        maxLines = maxLines
    )
}
