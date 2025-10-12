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

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.error_collection_not_found
import co.touchlab.kermit.Logger
import com.kborowy.cardahoy.data.repository.CardsRepository
import com.kborowy.cardahoy.data.repository.CollectionsRepository
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.domain.model.CardCollection
import com.kborowy.cardahoy.domain.model.CardCollectionStyle
import kotlin.uuid.Uuid
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.*
import org.jetbrains.compose.resources.getString

sealed class UiState {
    data object Loading : UiState()

    data class Success(val collection: CardCollection?, val allCards: List<Card>) : UiState()

    data class Error(val message: String) : UiState()
}

class CollectionViewModel(
    collectionId: Uuid?,
    private val collectionsRepo: CollectionsRepository,
    cardRepo: CardsRepository,
    private val log: Logger,
) : ViewModel() {

    val state: StateFlow<UiState> =
        if (collectionId != null)
                combine(collectionsRepo.getByIdFlow(collectionId), cardRepo.getAllCards()) {
                    collection,
                    cards ->
                    if (collection != null) {
                        UiState.Success(collection, cards)
                    } else {
                        log.w { "collection with id $collectionId does not exist" }
                        UiState.Error(getString(Res.string.error_collection_not_found))
                    }
                }
            else {
                cardRepo.getAllCards().map { UiState.Success(collection = null, allCards = it) }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = UiState.Loading,
            )

    fun updateCollection(
        collectionId: Uuid,
        name: String? = null,
        style: CardCollectionStyle? = null,
        cards: List<Card>? = null,
    ) =
        viewModelScope.async {
            collectionsRepo.update(collectionId, name = name, style = style, cards = cards)
            log.i {
                "updated collection $collectionId with name $name and number of cards ${cards?.size}"
            }
        }

    fun removeCollection(collectionId: Uuid) {
        viewModelScope.async {
            collectionsRepo.remove(collectionId)
            log.i { "Removed collection with id $collectionId" }
        }
    }

    fun createCollection(name: String, style: CardCollectionStyle, cards: List<Card>) =
        viewModelScope.async {
            collectionsRepo.create(name, style, cards)
            log.i { "created new collection $name" }
        }
}
