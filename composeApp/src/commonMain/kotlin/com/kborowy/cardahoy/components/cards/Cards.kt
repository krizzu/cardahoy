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
package com.kborowy.cardahoy.components.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.kborowy.cardahoy.components.BarcodeView
import com.kborowy.cardahoy.components.IconImage
import com.kborowy.cardahoy.domain.model.*
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.Body
import com.kborowy.cardahoy.utils.backgroundColor
import com.kborowy.cardahoy.utils.fontColor
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun CardView(
    card: Card,
    barcode: Barcode? = null,
    textSize: TextSize? = null,
    hideBarcode: Boolean = false,
    modifier: Modifier = Modifier,
) {
    CardView(
        cardName = card.name,
        style = card.style,
        textSize = textSize,
        barcode = barcode,
        hideBarcode = hideBarcode,
        modifier = modifier,
    )
}

@Composable
fun CardView(
    cardName: String,
    style: CardStyle,
    barcode: Barcode? = null,
    hideBarcode: Boolean = false,
    textSize: TextSize? = null,
    modifier: Modifier = Modifier,
) {

    if (barcode != null && !hideBarcode) {
        CardViewBase(
            modifier = modifier,
            background = style.backgroundColor,
            space = if (barcode.type == BarcodeType.QR_CODE) Spacing.L else Spacing.M,
            top = {
                CardName(
                    cardName,
                    nameColor = style.fontColor,
                    nameSize = textSize ?: TextSize.HeaderSmall,
                    cardIcon = style.icon,
                )
            },
            middle = { CardBarcode(barcode = barcode) },
        )
    } else {
        CardViewBase(
            modifier = modifier,
            background = style.backgroundColor,
            middle = {
                CardName(
                    cardName,
                    nameColor = style.fontColor,
                    cardIcon = style.icon,
                    nameSize = textSize ?: TextSize.HeaderSmall,
                    modifier = Modifier.fillMaxWidth(),
                    arrangementHorizontal = Arrangement.Center,
                )
            },
        )
    }
}

@Composable
private fun CardViewBase(
    top: (@Composable () -> Unit)? = null,
    middle: (@Composable () -> Unit)? = null,
    background: Color,
    modifier: Modifier = Modifier,
    padding: Spacing = Spacing.M,
    space: Spacing = Spacing.M,
) {
    Column(
        modifier =
            modifier
                .fillMaxWidth()
                .aspectRatio(1.586f)
                .shadow(
                    elevation = Spacing.s,
                    shape = RoundedCornerShape(Radius.m),
                    spotColor = Colors.foreground,
                    ambientColor = Colors.foreground,
                )
                .background(background)
                .clip(RoundedCornerShape(Radius.m))
                .padding(padding.value)
    ) {
        if (top != null) {
            top()
        }
        if (top != null && middle != null) {
            Spacer(modifier = Modifier.height(space.value))
        }
        if (middle != null) {
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) { middle() }
        }
    }
}

@Composable
private fun CardName(
    name: String,
    nameColor: Color,
    nameSize: TextSize = TextSize.HeaderSmall,
    cardIcon: Icon?,
    modifier: Modifier = Modifier,
    alignmentVertical: Alignment.Vertical = Alignment.CenterVertically,
    arrangementHorizontal: Arrangement.Horizontal = Arrangement.Start,
) {
    val iconSize =
        when (nameSize) {
            TextSize.XSmall,
            TextSize.Small -> 18.dp
            TextSize.Regular -> 20.dp
            TextSize.Large -> 24.dp
            TextSize.Header -> 36.dp
            TextSize.HeaderLarge -> 44.dp
            TextSize.HeaderSmall -> 28.dp
        }

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = alignmentVertical,
        horizontalArrangement = arrangementHorizontal,
    ) {
        cardIcon?.let {
            IconImage(it.name, size = iconSize, color = Color(it.colorArgb))
            Spacer(modifier = Modifier.width(Spacing.s))
        }
        Body(text = name, color = nameColor, size = nameSize)
    }
}

@Composable
private fun CardBarcode(barcode: Barcode, modifier: Modifier = Modifier) {

    val padding =
        if (barcode.type == BarcodeType.QR_CODE) PaddingValues(all = Spacing.s)
        else PaddingValues(top = Spacing.s, start = Spacing.m, end = Spacing.m)

    Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        BarcodeView(barcode = barcode, contentPadding = padding)
    }
}

@Preview
@Composable
fun CardViewPreview() {
    Column(
        modifier = Modifier.background(Color.White).padding(Spacing.m),
        verticalArrangement = Arrangement.spacedBy(Spacing.l),
    ) {
        CardView(
            cardName = "My card",
            style =
                CardStyle(
                    backgroundArgb = Color.Green.toArgb(),
                    fontColorArgb = Color.White.toArgb(),
                    icon = Icon(name = IconName.WIFI, colorArgb = Color.Blue.toArgb()),
                ),
            barcode = Barcode(type = BarcodeType.QR_CODE, value = "my qr code value is here"),
        )

        CardView(
            cardName = "My card minimal",
            style =
                CardStyle(
                    backgroundArgb = Colors.primary.toArgb(),
                    fontColorArgb = Color.White.toArgb(),
                    icon = Icon(name = IconName.WIFI, colorArgb = Colors.secondary.toArgb()),
                ),
            barcode = null,
        )
    }
}
