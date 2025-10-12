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

import com.kborowy.cardahoy.data.database.*
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.domain.model.CardStyle
import kotlin.uuid.Uuid
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface CardsRepository {
    fun getAllCards(): Flow<List<Card>>

    suspend fun getCard(cardId: Uuid): Card?

    suspend fun updateCard(
        cardId: Uuid,
        name: String? = null,
        barcode: Barcode? = null,
        style: CardStyle? = null,
    ): Card

    suspend fun createCard(
        name: String,
        barcode: Barcode,
        style: CardStyle,
        iconUrl: String? = null,
    ): Card

    suspend fun removeCard(cardId: Uuid)

    fun getFavoriteCards(): Flow<List<Card>>

    suspend fun addCardToFavorite(card: Card)

    suspend fun removeCardFromFavorite(card: Card)
}

internal class DefaultCardsRepository(db: CardAhoyDatabase) : CardsRepository {
    private val cardsDb = db.getCardDao()

    override fun getAllCards(): Flow<List<Card>> =
        cardsDb.getAll().map { it.map(CardWithStyle::toCard) }

    override suspend fun getCard(cardId: Uuid): Card? = cardsDb.getCardByCardId(cardId)?.toCard()

    override suspend fun createCard(
        name: String,
        barcode: Barcode,
        style: CardStyle,
        iconUrl: String?,
    ): Card {
        val rowId =
            cardsDb.addCard(
                CardEntity(
                    name = name,
                    barcodeType = barcode.type,
                    barcodeValue = barcode.value,
                    barcodeDisplay = barcode.displayValue,
                )
            )
        val cardEntity = cardsDb.getCardByRowId(rowId)!!
        cardsDb.addStyle(style.toEntity(cardEntity.cardId))
        return cardsDb.getCardByCardId(cardEntity.cardId)!!.toCard()
    }

    override suspend fun updateCard(
        cardId: Uuid,
        name: String?,
        barcode: Barcode?,
        style: CardStyle?,
    ): Card {

        if (name !== null || barcode !== null) {
            cardsDb.updateCard(
                cardId = cardId,
                name = name,
                barcodeType = barcode?.type,
                barcodeValue = barcode?.value,
                barcodeDisplay = barcode?.displayValue,
            )
        }

        style?.let {
            cardsDb.updateCardStyle(
                cardId,
                backgroundColorArgb = it.backgroundArgb,
                fontColorArgb = it.fontColorArgb,
                it.icon?.name,
                iconNameColorArgb = it.icon?.colorArgb,
            )
        }

        return cardsDb.getCardByCardId(cardId)!!.toCard()
    }

    override suspend fun removeCard(cardId: Uuid) {
        cardsDb.removeCardById(cardId)
    }

    override fun getFavoriteCards(): Flow<List<Card>> =
        cardsDb.getFavoriteCards().map { cards -> cards.map { it.card.toCard() } }

    override suspend fun addCardToFavorite(card: Card) {
        cardsDb.addFavoriteCard(Favorite(cardId = card.id))
    }

    override suspend fun removeCardFromFavorite(card: Card) {
        cardsDb.removeFavoriteCard(card.id)
    }
}
