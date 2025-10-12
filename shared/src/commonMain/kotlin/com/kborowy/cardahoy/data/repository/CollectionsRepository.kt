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
package com.kborowy.cardahoy.data.repository

import com.kborowy.cardahoy.data.database.CardAhoyDatabase
import com.kborowy.cardahoy.data.database.CollectionEntity
import com.kborowy.cardahoy.data.database.toCollection
import com.kborowy.cardahoy.data.database.toEntity
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.domain.model.CardCollection
import com.kborowy.cardahoy.domain.model.CardCollectionStyle
import kotlin.uuid.Uuid
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface CollectionsRepository {
    fun getAll(): Flow<List<CardCollection>>

    fun getByIdFlow(id: Uuid): Flow<CardCollection?>

    suspend fun getById(id: Uuid): CardCollection?

    suspend fun create(
        name: String,
        style: CardCollectionStyle,
        cards: List<Card> = listOf(),
    ): CardCollection

    suspend fun remove(collectionId: Uuid)

    suspend fun update(
        collectionId: Uuid,
        name: String? = null,
        style: CardCollectionStyle? = null,
        cards: List<Card>? = null,
    ): CardCollection

    suspend fun addCard(collectionId: Uuid, cardId: Uuid): CardCollection

    suspend fun removeCard(collectionId: Uuid, cardId: Uuid): CardCollection

    suspend fun addCards(collectionId: Uuid, vararg cardIds: Uuid): CardCollection

    suspend fun removeCards(collectionId: Uuid, vararg cardIds: Uuid): CardCollection
}

internal class DefaultCollectionsRepository(db: CardAhoyDatabase) : CollectionsRepository {
    private val collectionDb = db.collectionDao()

    override fun getAll(): Flow<List<CardCollection>> {
        return collectionDb.getCollections().map { collections ->
            collections.map { collection -> collection.toCollection() }
        }
    }

    override fun getByIdFlow(id: Uuid): Flow<CardCollection?> =
        collectionDb.getCollectionByIdFlow(id).map { it?.toCollection() }

    override suspend fun getById(id: Uuid): CardCollection? =
        collectionDb.getCollectionById(id)?.toCollection()

    override suspend fun create(
        name: String,
        style: CardCollectionStyle,
        cards: List<Card>,
    ): CardCollection {
        val id = collectionDb.createCollection(CollectionEntity(name = name), style)

        if (cards.isNotEmpty()) {
            collectionDb.addCardsToCollection(id, cards.map { it.id })
        }

        return collectionDb.getCollectionById(id)!!.toCollection()
    }

    override suspend fun remove(collectionId: Uuid) {
        collectionDb.removeCollection(collectionId)
    }

    override suspend fun update(
        collectionId: Uuid,
        name: String?,
        style: CardCollectionStyle?,
        cards: List<Card>?,
    ): CardCollection {
        name?.let { collectionDb.updateCollectionName(collectionId, it) }
        style?.let { collectionDb.updateCollectionStyle(it.toEntity(collectionId)) }
        cards?.let { collectionDb.replaceCardsInCollection(collectionId, it.map { c -> c.id }) }
        return collectionDb.getCollectionById(collectionId)!!.toCollection()
    }

    override suspend fun addCard(collectionId: Uuid, cardId: Uuid): CardCollection {
        collectionDb.addCardToCollection(collectionId = collectionId, cardId = cardId)
        return collectionDb.getCollectionById(id = collectionId)!!.toCollection()
    }

    override suspend fun removeCard(collectionId: Uuid, cardId: Uuid): CardCollection {
        collectionDb.removeCardFromCollection(collectionId, cardId)
        return collectionDb.getCollectionById(id = collectionId)!!.toCollection()
    }

    override suspend fun addCards(collectionId: Uuid, vararg cardIds: Uuid): CardCollection {
        collectionDb.addCardsToCollection(collectionId, cardIds.toList())
        return collectionDb.getCollectionById(id = collectionId)!!.toCollection()
    }

    override suspend fun removeCards(collectionId: Uuid, vararg cardIds: Uuid): CardCollection {
        collectionDb.removeCardsFromCollection(collectionId, cardIds.toList())
        return collectionDb.getCollectionById(id = collectionId)!!.toCollection()
    }
}
