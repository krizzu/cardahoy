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
package com.kborowy.cardahoy.features.cards

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cardahoy.composeapp.generated.resources.*
import com.composables.icons.lucide.*
import com.kborowy.cardahoy.components.ConfirmationDialog
import com.kborowy.cardahoy.components.cards.CardView
import com.kborowy.cardahoy.components.rememberBrightScreen.rememberBrightScreen
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.domain.model.CardCollection
import com.kborowy.cardahoy.features.cards.components.CardFilterBottomSheet
import com.kborowy.cardahoy.features.cards.components.CardViewBottomSheet
import com.kborowy.cardahoy.features.cards.components.FilterRow
import com.kborowy.cardahoy.features.cards.components.SheetActionButton
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.resources.stringResource

@Composable
fun CardsScreenContent(
    cards: List<Card>,
    collections: List<CardCollection>,
    removeCard: (card: Card) -> Unit,
    editCard: (card: Card) -> Unit,
    filter: CardFilter,
    setFilter: (CardFilter) -> Unit,
    checkFavorite: (Card) -> Boolean,
    toggleFavorite: (Card) -> Unit,
    modifier: Modifier = Modifier,
) {
    var visibleCard by remember { mutableStateOf<Card?>(null) }
    var filterOpen by remember { mutableStateOf(false) }
    val transAnim = remember { Animatable(1f) }
    var deleteModalData by remember { mutableStateOf<DeleteConfirmationModal?>(null) }

    LaunchedEffect(cards.isNotEmpty()) {
        transAnim.animateTo(0f, animationSpec = tween(durationMillis = 300))
    }

    Column(modifier.fillMaxSize().padding(horizontal = Spacing.l)) {
        FilterRow(
            filter = filter,
            onClick = { filterOpen = true },
            modifier = Modifier.fillMaxWidth(),
        )

        if (cards.isEmpty()) {
            Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(Spacing.s),
                ) {
                    Image(
                        imageVector = Lucide.ArchiveX,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        colorFilter = ColorFilter.tint(Colors.foreground.copy(alpha = 0.5f)),
                    )
                    Body(
                        text = stringResource(Res.string.no_cards_found),
                        align = TextAlign.Center,
                        color = Colors.foreground.copy(alpha = 0.5f),
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier.padding(top = Spacing.m),
                verticalArrangement = Arrangement.spacedBy(Spacing.xl),
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(Spacing.l),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.s),
                    modifier = Modifier.fillMaxSize(),
                ) {
                    items(cards, key = { it.id }) { card ->
                        CardView(
                            card = card,
                            textSize = TextSize.Large,
                            hideBarcode = true,
                            modifier =
                                Modifier.clickable(onClick = { visibleCard = card }).graphicsLayer {
                                    this.translationY = 150f * (transAnim.value)
                                    this.alpha = 1f - transAnim.value
                                },
                        )
                    }
                }
            }
        }
    }

    CardFilterBottomSheet(
        open = filterOpen,
        onClose = { filterOpen = false },
        onSelect = { setFilter(it) },
        initialFilter = filter,
        collections = collections,
    )

    ConfirmationDialog(
        title = deleteModalData?.title ?: "",
        description = deleteModalData?.description ?: "",
        visible = deleteModalData != null,
        onConfirm = {
            deleteModalData?.onConfirm()
            deleteModalData = null
        },
        onClose = { deleteModalData = null },
    )

    CardViewBottomSheet(visibleCard = visibleCard, onClose = { visibleCard = null }) { card ->
        Column(
            Modifier.fillMaxWidth().padding(horizontal = Spacing.l, vertical = Spacing.xxl),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Spacing.xl),
        ) {
            CardView(
                card = card,
                barcode = card.barcode,
                textSize = TextSize.HeaderSmall,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(Spacing.xxl))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.Bottom,
            ) {
                SheetActionButton(
                    text = stringResource(Res.string.favorite),
                    onClick = { toggleFavorite(card) },
                    iconVector = if (checkFavorite(card)) Lucide.Star else Lucide.StarOff,
                    color = if (checkFavorite(card)) Colors.accent else Colors.foreground,
                )

                Spacer(Modifier.width(Spacing.m))

                SheetActionButton(
                    text = stringResource(Res.string.edit_card),
                    onClick = {
                        visibleCard = null
                        editCard(card)
                    },
                    iconVector = Lucide.Pencil,
                    color = Colors.cardForeground,
                )

                Spacer(Modifier.width(Spacing.m))

                val removeTitle = stringResource(Res.string.remove_card)
                val removeDescription =
                    stringResource(Res.string.label_confirm_card_removal, card.name)
                SheetActionButton(
                    text = stringResource(Res.string.remove_card),
                    onClick = {
                        deleteModalData =
                            DeleteConfirmationModal(
                                title = removeTitle,
                                description = removeDescription,
                                onConfirm = {
                                    visibleCard = null
                                    removeCard(card)
                                },
                            )
                    },
                    iconVector = Lucide.Trash2,
                    color = Colors.destructive,
                )

                Spacer(Modifier.width(Spacing.m))

                var brightEnabled by remember { mutableStateOf(false) }
                rememberBrightScreen(brightEnabled)

                SheetActionButton(
                    text =
                        stringResource(
                            if (brightEnabled) Res.string.light_on else Res.string.light_off
                        ),
                    onClick = { brightEnabled = !brightEnabled },
                    iconVector = if (brightEnabled) Lucide.Lightbulb else Lucide.LightbulbOff,
                    color = Colors.cardForeground,
                )
            }
        }
    }
}

@Immutable
private class DeleteConfirmationModal(
    val title: String,
    val description: String,
    val onConfirm: () -> Unit,
)
