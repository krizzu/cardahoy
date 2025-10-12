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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import cardahoy.ui_components.generated.resources.Montserrat_Bold
import cardahoy.ui_components.generated.resources.Montserrat_Regular
import cardahoy.ui_components.generated.resources.Res
import cardahoy.ui_components.generated.resources.SourceCodePro_Regular
import com.composeunstyled.Text
import org.jetbrains.compose.resources.Font

internal enum class FontType {
    SansSerif,
    Monospace,
}

@Composable
internal fun TextBase(
    text: String,
    color: Color,
    weight: FontWeight,
    size: TextUnit,
    align: TextAlign,
    lineHeight: TextUnit,
    modifier: Modifier = Modifier,
    fontType: FontType = FontType.SansSerif,
    decoration: TextDecoration,
    overflow: TextOverflow,
    maxLines: Int = Int.MAX_VALUE
) {

    Text(
        text = text,
        color = color,
        textAlign = align,
        fontWeight = weight,
        fontSize = size,
        lineHeight = lineHeight,
        fontFamily = rememberFont(fontType),
        modifier = modifier,
        style = TextStyle(textDecoration = decoration),
        overflow = overflow,
        maxLines = maxLines
    )
}

@Composable
internal fun rememberFont(type: FontType): FontFamily {
    val monospace = rememberSourceCodeProFont()
    val sansSerif = rememberMontserratFont()
    return if (type == FontType.Monospace) monospace else sansSerif
}

@Composable
private fun rememberSourceCodeProFont(): FontFamily {
    val fontRegular = Font(Res.font.SourceCodePro_Regular, FontWeight.Normal)
    return remember { FontFamily(fontRegular) }
}

@Composable
private fun rememberMontserratFont(): FontFamily {
    val fontRegular = Font(Res.font.Montserrat_Regular, FontWeight.Normal)
    val fontBold = Font(Res.font.Montserrat_Bold, FontWeight.Bold)
    return remember { FontFamily(fontRegular, fontBold) }
}
