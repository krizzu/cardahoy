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
package com.kborowy.cardahoy.features.cards.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.RadioButton
import androidx.compose.material.RadioButtonDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cardahoy.composeapp.generated.resources.*
import com.composables.core.HorizontalSeparator
import com.kborowy.cardahoy.components.BaseBottomSheet
import com.kborowy.cardahoy.domain.model.CardCollection
import com.kborowy.cardahoy.features.cards.CardFilter
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.buttons.ButtonPrimary
import com.kborowy.cardahoy.ui.multi_select.MultiSelect
import com.kborowy.cardahoy.ui.multi_select.Selectable
import com.kborowy.cardahoy.ui.multi_select.rememberSelectables
import com.kborowy.cardahoy.ui.typography.Body
import com.kborowy.cardahoy.ui.typography.Header
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
private fun RadioItem(
    selected: Boolean,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.s),
        modifier =
            modifier
                .padding(vertical = Spacing.s)
                .clickable(onClick = onClick, indication = null, interactionSource = null),
    ) {
        RadioButton(selected = selected, onClick = null, colors = colors())
        Body(text = text)
    }
}

@Composable
private fun CardFilterContent(
    filter: CardFilter,
    collections: List<CardCollection>,
    onSelect: (CardFilter) -> Unit,
) {
    var selectedFilter by remember { mutableStateOf(filter.toFilter()) }

    val selectedCollections = rememberSelectables {
        var selected: List<SelectableCollection> = listOf()
        if (filter is CardFilter.Collections) {
            selected = filter.selected.toSelectable()
        }
        selected
    }

    fun save() {
        if (selectedFilter == FilterOption.Collections) {
            onSelect(selectedFilter.toFilter(selectedCollections.list.map { it.collection }))
        } else {
            onSelect(selectedFilter.toFilter(listOf()))
        }
    }

    Column(modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)) {
        Box(modifier = Modifier.padding(horizontal = Spacing.l)) {
            Header(text = stringResource(Res.string.filters), size = TextSize.HeaderSmall)
        }
        HorizontalSeparator(
            color = Colors.accent,
            modifier = Modifier.padding(vertical = Spacing.m),
        )
        Column(
            modifier =
                Modifier.padding(Spacing.l).let {
                    // this will make the content jump, but we need to limit lazy list inside
                    // MultiSelect
                    // otherwise there would be no space for a button
                    if (selectedFilter == FilterOption.Collections) it.weight(1f) else it
                }
        ) {
            Body("${stringResource(Res.string.show)}:", bold = true)

            Spacer(modifier = Modifier.height(Spacing.m))

            RadioItem(
                selected = selectedFilter == FilterOption.All,
                onClick = { selectedFilter = FilterOption.All },
                text = stringResource(Res.string.all_cards),
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(Spacing.m))

            RadioItem(
                selected = selectedFilter == FilterOption.Favorite,
                onClick = { selectedFilter = FilterOption.Favorite },
                text = stringResource(Res.string.favorite_cards),
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(Spacing.m))

            RadioItem(
                selected = selectedFilter == FilterOption.Collections,
                onClick = { selectedFilter = FilterOption.Collections },
                text = stringResource(Res.string.from_collections),
                modifier = Modifier.fillMaxWidth(),
            )

            AnimatedVisibility(selectedFilter == FilterOption.Collections) {
                Column {
                    Spacer(modifier = Modifier.height(Spacing.m))
                    HorizontalSeparator(color = Colors.accent)
                    Spacer(modifier = Modifier.height(Spacing.m))

                    Body("${stringResource(Res.string.collections)}:", bold = true)
                    Spacer(modifier = Modifier.height(Spacing.m))

                    if (collections.isEmpty()) {
                        Body(
                            stringResource(Res.string.no_collections),
                            size = TextSize.Small,
                            color = Colors.foreground.copy(0.5f),
                        )
                    } else {
                        MultiSelect(
                            selectable = collections.toSelectable(),
                            selected = selectedCollections.list,
                            add = { selectedCollections.add(it) },
                            checkboxColor = Colors.accent,
                            remove = { selectedCollections.remove(it) },
                        )
                    }
                }
            }
        }
        Box(
            modifier = Modifier.fillMaxWidth().padding(top = Spacing.l),
            contentAlignment = Alignment.Center,
        ) {
            ButtonPrimary(
                disabled =
                    selectedFilter == FilterOption.Collections &&
                        selectedCollections.list.isEmpty(),
                text = stringResource(Res.string.save),
                modifier = Modifier.widthIn(min = 120.dp),
                onClick = ::save,
            )
        }
    }
}

@Preview
@Composable
private fun ContentPreview() {
    Box(modifier = Modifier.fillMaxSize().background(Colors.card).padding(Spacing.m)) {
        CardFilterContent(
            filter = CardFilter.Collections(listOf()),
            collections = listOf(),
            onSelect = {},
        )
    }
}

@Composable
fun CardFilterBottomSheet(
    open: Boolean,
    initialFilter: CardFilter,
    collections: List<CardCollection>,
    onSelect: (CardFilter) -> Unit,
    onClose: () -> Unit,
) {

    BaseBottomSheet(open = open, onClose = onClose) {
        CardFilterContent(
            filter = initialFilter,
            collections = collections,
            onSelect = {
                onSelect(it)
                onClose()
            },
        )
    }
}

private enum class FilterOption {
    All,
    Favorite,
    Collections,
}

@Composable
private fun colors() =
    RadioButtonDefaults.colors(
        selectedColor = Colors.accent,
        unselectedColor = Colors.input,
        disabledColor = Colors.input.copy(alpha = 0.7f),
    )

private fun CardFilter.toFilter(): FilterOption =
    when (this) {
        is CardFilter.All -> FilterOption.All
        is CardFilter.Favorite -> FilterOption.Favorite
        is CardFilter.Collections -> FilterOption.Collections
    }

private fun FilterOption.toFilter(collections: List<CardCollection>): CardFilter =
    when (this) {
        FilterOption.All -> CardFilter.All
        FilterOption.Favorite -> CardFilter.Favorite
        FilterOption.Collections -> CardFilter.Collections(collections)
    }

data class SelectableCollection(val collection: CardCollection) : Selectable {
    override val id: String = collection.id.toString()
    override val title: String = collection.name
}

private fun List<CardCollection>.toSelectable(): List<SelectableCollection> =
    this.map { SelectableCollection(it) }
