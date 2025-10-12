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

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.*
import androidx.compose.material.FabPosition
import androidx.compose.material.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.add_card
import cardahoy.composeapp.generated.resources.my_cards
import com.kborowy.cardahoy.components.FloatingAddButton
import com.kborowy.cardahoy.components.NavHeader
import com.kborowy.cardahoy.components.loading.LoadingIconAnim
import com.kborowy.cardahoy.features.cards.components.CollectionsNavAction
import com.kborowy.cardahoy.features.cards.components.SearchNavAction
import com.kborowy.cardahoy.features.cards.components.SearchNavHeader
import com.kborowy.cardahoy.theme.Colors
import kotlin.uuid.Uuid
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CardsScreen(
    navigateAddCard: () -> Unit,
    navigateToModifyCard: (cardId: Uuid) -> Unit,
    navigateToCollections: () -> Unit,
    viewModel: CardsViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var searchEnabled by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf<String?>(null) }
    val filter by viewModel.filter.collectAsStateWithLifecycle()

    Scaffold(
        backgroundColor = Colors.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            AnimatedContent(
                targetState = searchEnabled,
                transitionSpec = {
                    fadeIn(tween(durationMillis = 300, delayMillis = 90))
                        .togetherWith(fadeOut(tween(durationMillis = 300)))
                },
            ) { enabled ->
                if (enabled.not()) {
                    NavHeader(
                        title = stringResource(Res.string.my_cards),
                        actions = {
                            SearchNavAction(onClick = { searchEnabled = true })
                            CollectionsNavAction(onClick = navigateToCollections)
                        },
                    )
                } else {
                    SearchNavHeader(
                        value = searchQuery ?: "",
                        onUpdate = { update -> searchQuery = update },
                        onCancel = {
                            searchEnabled = false
                            searchQuery = null
                        },
                    )
                }
            }
        },
        floatingActionButtonPosition = FabPosition.End,
        floatingActionButton = {
            FloatingAddButton(onClick = navigateAddCard, text = stringResource(Res.string.add_card))
        },
    ) { paddingValues ->
        when (val state = uiState) {
            is CardsUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    LoadingIconAnim()
                }
            }
            is CardsUiState.Success -> {

                var cards =
                    when {
                        filter == CardFilter.Favorite -> state.favorites
                        else -> state.cards
                    }

                if (!searchQuery.isNullOrEmpty()) {
                    cards = cards.filter { it.name.contains(searchQuery!!, ignoreCase = true) }
                }

                CardsScreenContent(
                    cards = cards,
                    collections = state.collections,
                    removeCard = { card -> viewModel.removeCard(card) },
                    editCard = { card -> navigateToModifyCard(card.id) },
                    filter = filter,
                    setFilter = viewModel::setFilter,
                    checkFavorite = { state.favorites.contains(it) },
                    toggleFavorite = { card ->
                        if (state.favorites.contains(card)) {
                            viewModel.removeFavorite(card)
                        } else {
                            viewModel.addFavorite(card)
                        }
                    },
                    modifier = Modifier.padding(paddingValues),
                )
            }
        }
    }
}
