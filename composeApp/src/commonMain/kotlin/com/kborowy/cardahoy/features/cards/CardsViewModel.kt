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

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import com.kborowy.cardahoy.data.repository.CardsRepository
import com.kborowy.cardahoy.data.repository.CollectionsRepository
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.domain.model.CardCollection
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed interface CardsUiState {
    data object Loading : CardsUiState

    data class Success(
        val cards: List<Card>,
        val collections: List<CardCollection>,
        val favorites: List<Card>,
    ) : CardsUiState
}

sealed interface CardFilter {
    data object All : CardFilter

    data object Favorite : CardFilter

    data class Collections(val selected: List<CardCollection>) : CardFilter
}

class CardsViewModel(
    private val cardsRepo: CardsRepository,
    collectionsRepo: CollectionsRepository,
    private val log: Logger,
) : ViewModel() {

    private val filterFlow = MutableStateFlow<CardFilter>(CardFilter.All)
    val filter = filterFlow.asStateFlow()

    val uiState: StateFlow<CardsUiState> =
        combine(
                cardsRepo.getAllCards(),
                collectionsRepo.getAll(),
                filterFlow,
                cardsRepo.getFavoriteCards(),
            ) { cards, collections, filter, favorites ->
                when (val f = filter) {
                    CardFilter.Favorite,
                    is CardFilter.All -> CardsUiState.Success(cards, collections, favorites)
                    is CardFilter.Collections -> {
                        val filtered =
                            f.selected.flatMap { col -> col.cards }.distinctBy { c -> c.id }
                        CardsUiState.Success(filtered, collections, favorites)
                    }
                }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CardsUiState.Loading)

    fun removeCard(card: Card) {
        viewModelScope.launch { cardsRepo.removeCard(card.id) }
    }

    fun setFilter(filter: CardFilter) {
        filterFlow.update { filter }
        log.i { "filter set to $filter" }
    }

    fun addFavorite(card: Card) {
        viewModelScope.launch {
            cardsRepo.addCardToFavorite(card)
            log.i { "added ${card.id} to favorite" }
        }
    }

    fun removeFavorite(card: Card) {
        viewModelScope.launch {
            cardsRepo.removeCardFromFavorite(card)
            log.i { "removed ${card.id} from favorite" }
        }
    }
}
