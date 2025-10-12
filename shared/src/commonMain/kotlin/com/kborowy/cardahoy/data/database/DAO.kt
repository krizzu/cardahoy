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
package com.kborowy.cardahoy.data.database

import androidx.room.*
import androidx.room.OnConflictStrategy.Companion.IGNORE
import com.kborowy.cardahoy.domain.model.BarcodeType
import com.kborowy.cardahoy.domain.model.CardCollectionStyle
import com.kborowy.cardahoy.domain.model.IconName
import kotlin.uuid.Uuid
import kotlinx.coroutines.flow.Flow

@Dao
interface CardDAO {
    @Transaction @Query("SELECT * from cards") fun getAll(): Flow<List<CardWithStyle>>

    @Insert suspend fun addCard(card: CardEntity): Long

    @Query("SELECT * from cards where cards.id = :id")
    suspend fun getCardByRowId(id: Long): CardEntity?

    @Transaction
    @Query("SELECT * from cards where cards.card_id = :cardId")
    suspend fun getCardByCardId(cardId: Uuid): CardWithStyle?

    @Insert suspend fun addStyle(style: CardStyleEntity)

    @Query(
        """
        UPDATE cards SET
            name = CASE WHEN :name IS NOT NULL THEN :name else name END,
            barcode_type = CASE WHEN :barcodeType IS NOT NULL THEN :barcodeType else barcode_type END,
            barcode_value = CASE WHEN :barcodeValue IS NOT NULL THEN :barcodeValue else barcode_value END,
            barcode_display_value = CASE WHEN :barcodeDisplay IS NOT NULL THEN :barcodeDisplay else barcode_display_value END
        WHERE cards.card_id = :cardId
        """
    )
    suspend fun updateCard(
        cardId: Uuid,
        name: String?,
        barcodeType: BarcodeType?,
        barcodeValue: String?,
        barcodeDisplay: String?,
    )

    @Query(
        """
        UPDATE card_styles
        SET
            background_color_argb = CASE WHEN :backgroundColorArgb IS NOT NULL THEN :backgroundColorArgb else background_color_argb END,
            font_color_argb = CASE WHEN :fontColorArgb IS NOT NULL THEN :fontColorArgb else font_color_argb END,
            icon_name = :iconName,
            icon_color_argb = CASE WHEN :iconName IS NOT NULL AND :iconNameColorArgb IS NOT NULL THEN :iconNameColorArgb else NULL END
        WHERE card_styles.card_id = :cardId
    """
    )
    suspend fun updateCardStyle(
        cardId: Uuid,
        backgroundColorArgb: Int?,
        fontColorArgb: Int?,
        iconName: IconName?,
        iconNameColorArgb: Int?,
    ): Int

    @Transaction
    @Query("""
        DELETE FROM cards
        WHERE cards.card_id = :id
    """)
    suspend fun removeCardById(id: Uuid)

    @Transaction
    @Query("SELECT * FROM favorite_cards")
    fun getFavoriteCards(): Flow<List<FavoriteCard>>

    @Transaction
    @Query("SELECT * FROM favorite_cards WHERE card_id = :cardId")
    suspend fun getFavoriteCardById(cardId: Uuid): FavoriteCard?

    @Insert(onConflict = IGNORE) @Transaction suspend fun addFavoriteCard(card: Favorite): Long

    @Query("DELETE FROM favorite_cards WHERE card_id = :cardId")
    suspend fun removeFavoriteCard(cardId: Uuid)
}

@Dao
interface CollectionDAO {
    @Transaction
    @Query(" SELECT * from collections")
    fun getCollections(): Flow<List<CollectionWithCardsAndStyle>>

    @Query("UPDATE collections SET name = :name WHERE collection_id = :collectionId")
    suspend fun updateCollectionName(collectionId: Uuid, name: String)

    @Upsert() suspend fun updateCollectionStyle(style: CollectionStyleEntity)

    @Transaction
    @Query("SELECT * from collections WHERE collection_id = :id")
    fun getCollectionByIdFlow(id: Uuid): Flow<CollectionWithCardsAndStyle?>

    @Transaction
    @Query("SELECT * from collections WHERE collection_id = :id")
    suspend fun getCollectionById(id: Uuid): CollectionWithCardsAndStyle?

    @Query("SELECT * from collections WHERE id = :rowId")
    suspend fun getCollectionByRowId(rowId: Long): CollectionEntity?

    @Insert suspend fun insertCollection(collection: CollectionEntity): Long

    @Insert suspend fun insertCollectionStyle(style: CollectionStyleEntity)

    @Transaction
    @Query("DELETE FROM collections WHERE collection_id = :collectionId")
    suspend fun removeCollection(collectionId: Uuid)

    @Query(
        "INSERT OR IGNORE INTO collections_cards (collection_id, card_id) VALUES (:collectionId, :cardId)"
    )
    suspend fun addCardToCollection(collectionId: Uuid, cardId: Uuid)

    @Query(
        "DELETE FROM collections_cards WHERE collection_id = :collectionId AND card_id = :cardId"
    )
    suspend fun removeCardFromCollection(collectionId: Uuid, cardId: Uuid)

    @Transaction
    @Query("DELETE FROM collections_cards WHERE collection_id = :collectionId")
    suspend fun removeAllCardsFromCollection(collectionId: Uuid)

    /**
     * ===================
     * Custom transactions
     * ===================
     */
    @Transaction
    suspend fun replaceCardsInCollection(
        collectionId: Uuid,
        cards: List<Uuid>,
    ): CollectionWithCardsAndStyle? {
        removeAllCardsFromCollection(collectionId)
        return addCardsToCollection(collectionId, cards)
    }

    @Transaction
    suspend fun addCardsToCollection(
        collectionId: Uuid,
        cardIds: List<Uuid>,
    ): CollectionWithCardsAndStyle? {

        for (cardId in cardIds) {
            addCardToCollection(collectionId, cardId)
        }

        return getCollectionById(collectionId)
    }

    @Transaction
    suspend fun removeCardsFromCollection(
        collectionId: Uuid,
        cardIds: List<Uuid>,
    ): CollectionWithCardsAndStyle? {

        for (cardId in cardIds) {
            removeCardFromCollection(collectionId, cardId)
        }

        return getCollectionById(collectionId)
    }

    @Transaction
    suspend fun createCollection(collection: CollectionEntity, style: CardCollectionStyle): Uuid {
        val rowId = insertCollection(collection)
        val col = getCollectionByRowId(rowId)!!
        insertCollectionStyle(style.toEntity(col.collectionId))
        return col.collectionId
    }
}
