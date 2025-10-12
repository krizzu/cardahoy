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
package com.kborowy.cardahoy.features.modify_collection

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import cardahoy.composeapp.generated.resources.*
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.domain.model.CardCollection
import com.kborowy.cardahoy.domain.model.CardCollectionStyle
import com.kborowy.cardahoy.domain.model.Icon
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.TextSize
import com.kborowy.cardahoy.theme.m
import com.kborowy.cardahoy.ui.buttons.ButtonPrimary
import com.kborowy.cardahoy.ui.card.Card
import com.kborowy.cardahoy.ui.inputs.TextInput
import com.kborowy.cardahoy.ui.multi_select.MultiSelect
import com.kborowy.cardahoy.ui.multi_select.Selectable
import com.kborowy.cardahoy.ui.multi_select.rememberSelectables
import com.kborowy.cardahoy.ui.typography.Body
import com.kborowy.cardahoy.utils.toColor
import org.jetbrains.compose.resources.stringResource

@Composable
fun ModifyCollectionContent(
    collectionName: String,
    style: CardCollectionStyle,
    collectionCards: List<Card>,
    availableCards: List<Card>,
    onSave: (name: String, style: CardCollectionStyle, cards: List<Card>) -> Unit,
    modifier: Modifier = Modifier,
) {
    var name by remember { mutableStateOf(collectionName) }
    var iconName by remember { mutableStateOf(style.icon?.name) }
    var iconColor by remember { mutableStateOf(style.icon?.colorArgb.toColor()) }
    var background by remember { mutableStateOf(Color(style.backgroundColorArgb)) }
    var inputTouched by remember { mutableStateOf(false) }
    val nameError =
        if (name.length <= 2 && inputTouched)
            stringResource(Res.string.error_collection_name_too_short)
        else null
    val selectable = rememberSelectables { collectionCards.toSelectable() }

    fun saveCard() {
        var icon: Icon? = null
        if (iconName != null && iconColor != null) {
            icon = Icon(name = iconName!!, colorArgb = iconColor!!.toArgb())
        }
        onSave(
            name,
            CardCollectionStyle(backgroundColorArgb = background.toArgb(), icon = icon),
            selectable.list.map { it.card },
        )
    }

    Column(modifier = modifier.fillMaxSize().padding(horizontal = Spacing.m)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            spacing = Spacing.XL,
            footer = {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    ButtonPrimary(
                        text = stringResource(Res.string.save),
                        onClick = ::saveCard,
                        disabled = name.length <= 2,
                        modifier = Modifier.widthIn(min = 120.dp),
                    )
                }
            },
        ) {
            TextInput(
                value = name,
                onChange = { name = it },
                onBlur = { inputTouched = true },
                placeholder = stringResource(Res.string.enter_collection_name),
                label = stringResource(Res.string.collection_name),
                error = nameError,
            )

            Column {
                Body(
                    "${stringResource(Res.string.select_cards)}:",
                    bold = true,
                    size = TextSize.Small,
                )
                Spacer(modifier = Modifier.height(Spacing.m))
                if (availableCards.isEmpty()) {
                    Body(
                        stringResource(Res.string.no_cards_found),
                        color = Colors.foreground.copy(alpha = 0.5f),
                        size = TextSize.Small,
                    )
                } else {
                    MultiSelect(
                        selectable = availableCards.toSelectable(),
                        selected = selectable.list,
                        add = { selectable.add(it) },
                        checkboxColor = Colors.accent,
                        modifier = Modifier.heightIn(max = 400.dp),
                        remove = { selectable.remove(it) },
                    )
                }
            }
        }
    }
}

@Composable
fun ModifyCollectionContent(
    collection: CardCollection,
    availableCards: List<Card>,
    onSave: (name: String, style: CardCollectionStyle, cards: List<Card>) -> Unit,
    modifier: Modifier = Modifier,
) {
    ModifyCollectionContent(
        collectionName = collection.name,
        style = collection.style,
        availableCards = availableCards,
        collectionCards = collection.cards,
        modifier = modifier,
        onSave = onSave,
    )
}

private data class SelectableCard(val card: Card) : Selectable {
    override val id: String = card.id.toString()
    override val title: String = card.name
}

private fun List<Card>.toSelectable(): List<SelectableCard> = this.map { SelectableCard(it) }
