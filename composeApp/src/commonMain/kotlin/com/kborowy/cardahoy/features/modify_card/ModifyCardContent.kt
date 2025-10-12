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
package com.kborowy.cardahoy.features.modify_card

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import cardahoy.composeapp.generated.resources.*
import com.kborowy.cardahoy.components.ColorSelector
import com.kborowy.cardahoy.components.cards.CardView
import com.kborowy.cardahoy.domain.model.*
import com.kborowy.cardahoy.features.modify_card.components.IconSelectBottomSheet
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.buttons.ButtonGhost
import com.kborowy.cardahoy.ui.buttons.ButtonLink
import com.kborowy.cardahoy.ui.buttons.ButtonPrimary
import com.kborowy.cardahoy.ui.card.Card
import com.kborowy.cardahoy.ui.inputs.TextInput
import com.kborowy.cardahoy.ui.typography.Body
import com.kborowy.cardahoy.utils.random
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ModifyCardContent(
    initialCardName: String,
    initialStyle: CardStyle,
    barcode: Barcode,
    onSaveCard: (cardName: String, cardStyle: CardStyle) -> Unit,
    modifier: Modifier = Modifier,
) {
    val focus = LocalFocusManager.current
    var cardName by remember { mutableStateOf(initialCardName) }
    var backgroundColor by remember { mutableStateOf(Color(initialStyle.backgroundArgb)) }
    var fontColor by remember { mutableStateOf(Color(initialStyle.fontColorArgb)) }
    var iconName by remember { mutableStateOf(initialStyle.icon?.name) }
    var iconColor by remember {
        mutableStateOf(initialStyle.icon?.colorArgb?.let { Color(it) } ?: Color.random())
    }
    var iconSelectorOpen by remember { mutableStateOf(false) }

    fun getUpdatedIcon(): Icon? = iconName?.let { Icon(name = it, colorArgb = iconColor.toArgb()) }

    val updatedStyle =
        CardStyle(
            backgroundArgb = backgroundColor.toArgb(),
            fontColorArgb = fontColor.toArgb(),
            icon = getUpdatedIcon(),
        )

    fun saveCard() {
        val updatedIcon = getUpdatedIcon()

        onSaveCard(
            cardName,
            initialStyle.copy(
                backgroundArgb = backgroundColor.toArgb(),
                fontColorArgb = fontColor.toArgb(),
                icon = updatedIcon,
            ),
        )
    }

    Column(
        modifier =
            modifier
                .padding(horizontal = Spacing.m)
                .verticalScroll(state = rememberScrollState())
                .clickable(indication = null, interactionSource = null) { focus.clearFocus() }
    ) {
        CardView(cardName = cardName, barcode = barcode, style = updatedStyle)

        Spacer(modifier = Modifier.height(Spacing.xxl))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.l)) {
                TextInput(
                    value = cardName,
                    onChange = { cardName = it },
                    label = stringResource(Res.string.card_name),
                )

                FormInput(label = stringResource(Res.string.card_background_color)) {
                    ColorSelector(selected = backgroundColor, onSelect = { backgroundColor = it })
                }

                FormInput(label = stringResource(Res.string.card_font_color)) {
                    ColorSelector(selected = fontColor, onSelect = { fontColor = it })
                }

                val icon = iconName?.name?.lowercase()?.replace("_", " ")
                FormInput(label = stringResource(Res.string.icon_name)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.height(IntrinsicSize.Min),
                    ) {
                        ButtonGhost(
                            text = icon ?: stringResource(Res.string.select_icon),
                            color =
                                if (icon != null) Colors.foreground
                                else Colors.foreground.copy(alpha = 0.5f),
                            onClick = { iconSelectorOpen = true },
                            backgroundColor = Colors.card,
                        )
                        if (icon != null) {
                            Spacer(modifier = Modifier.width(Spacing.s))
                            ButtonLink(
                                stringResource(Res.string.remove),
                                onClick = { iconName = null },
                                color = Colors.destructive,
                                textSize = TextSize.Small,
                            )
                        }
                    }
                }

                if (icon != null) {
                    FormInput(label = stringResource(Res.string.icon_color)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            ColorSelector(selected = iconColor, onSelect = { iconColor = it })
                            Spacer(modifier = Modifier.width(Spacing.s))
                            ButtonLink(
                                stringResource(Res.string.match_font).lowercase(),
                                onClick = { iconColor = fontColor },
                                color = Colors.foreground,
                                textSize = TextSize.Small,
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(Spacing.xxl))

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            ButtonPrimary(
                onClick = ::saveCard,
                disabled = cardName.length < 3,
                modifier = Modifier.widthIn(min = 120.dp),
                text = stringResource(Res.string.save),
            )
        }
    }

    IconSelectBottomSheet(
        open = iconSelectorOpen,
        onClose = { iconSelectorOpen = false },
        onSelect = { iconName = it },
    )
}

@Composable
fun FormInput(label: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
        Body(label, bold = true, size = TextSize.Small)
        content()
    }
}

@Preview
@Composable
fun PreviewCardContent() {

    val style =
        CardStyle(
            backgroundArgb = Color.Black.toArgb(),
            fontColorArgb = Color.White.toArgb(),
            icon = Icon(name = IconName.SHOPPING_BAG, colorArgb = Color.White.toArgb()),
        )

    ModifyCardContent(
        initialCardName = "My preview card",
        initialStyle = style,
        barcode = Barcode(value = "123456789", type = BarcodeType.QR_CODE),
        onSaveCard = { _, _ -> },
    )
}
