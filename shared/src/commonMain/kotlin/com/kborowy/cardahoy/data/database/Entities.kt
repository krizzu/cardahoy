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
import com.kborowy.cardahoy.domain.model.BarcodeType
import com.kborowy.cardahoy.domain.model.IconName
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.uuid.Uuid

@Entity(tableName = "cards", indices = [Index(value = ["card_id"], unique = true)])
data class CardEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "card_id") val cardId: Uuid = Uuid.random(),
    val name: String,
    @ColumnInfo(name = "barcode_type") val barcodeType: BarcodeType,
    @ColumnInfo(name = "barcode_value") val barcodeValue: String,
    @ColumnInfo(name = "barcode_display_value") val barcodeDisplay: String,
)

@Entity(
    tableName = "card_styles",
    foreignKeys =
        [
            ForeignKey(
                entity = CardEntity::class,
                parentColumns = ["card_id"],
                childColumns = ["card_id"],
                onUpdate = ForeignKey.CASCADE,
                onDelete = ForeignKey.CASCADE,
            )
        ],
)
data class CardStyleEntity(
    @PrimaryKey @ColumnInfo(name = "card_id") val cardId: Uuid,
    @ColumnInfo(name = "background_color_argb") val backgroundColorArgb: Int,
    @ColumnInfo(name = "font_color_argb") val fontColorArgb: Int,
    @ColumnInfo(name = "icon_name") val iconName: IconName?,
    @ColumnInfo(name = "icon_color_argb") val iconColor: Int?,
)

@Entity(
    tableName = "favorite_cards",
    foreignKeys =
        [
            ForeignKey(
                entity = CardEntity::class,
                parentColumns = ["card_id"],
                childColumns = ["card_id"],
                onUpdate = ForeignKey.CASCADE,
                onDelete = ForeignKey.CASCADE,
            )
        ],
)
data class Favorite
@OptIn(ExperimentalTime::class)
constructor(
    @PrimaryKey @ColumnInfo(name = "card_id") val cardId: Uuid,
    @ColumnInfo(name = "created_at") val createdAt: Long = Clock.System.now().epochSeconds,
)

data class FavoriteCard(
    @Embedded val info: Favorite,
    @Relation(entity = CardEntity::class, parentColumn = "card_id", entityColumn = "card_id")
    val card: CardWithStyle,
)

data class CardWithStyle(
    @Embedded val card: CardEntity,
    @Relation(parentColumn = "card_id", entityColumn = "card_id") val style: CardStyleEntity,
)

@Entity(tableName = "collections", indices = [Index(value = ["collection_id"], unique = true)])
data class CollectionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "collection_id") val collectionId: Uuid = Uuid.random(),
    val name: String,
)

@Entity(
    tableName = "collection_styles",
    foreignKeys =
        [
            ForeignKey(
                CollectionEntity::class,
                parentColumns = ["collection_id"],
                childColumns = ["collection_id"],
                onDelete = ForeignKey.CASCADE,
                onUpdate = ForeignKey.CASCADE,
            )
        ],
)
data class CollectionStyleEntity(
    @PrimaryKey @ColumnInfo(name = "collection_id") val collectionId: Uuid,
    @ColumnInfo(name = "background_color_argb") val backgroundColorArgb: Int,
    @ColumnInfo(name = "icon_name") val iconName: IconName?,
    @ColumnInfo(name = "icon_color_argb") val iconColor: Int?,
)

@Entity(
    primaryKeys = ["card_id", "collection_id"],
    tableName = "collections_cards",
    foreignKeys =
        [
            ForeignKey(
                CollectionEntity::class,
                parentColumns = ["collection_id"],
                childColumns = ["collection_id"],
                onDelete = ForeignKey.CASCADE,
                onUpdate = ForeignKey.CASCADE,
            ),
            ForeignKey(
                CardEntity::class,
                parentColumns = ["card_id"],
                childColumns = ["card_id"],
                onDelete = ForeignKey.CASCADE,
                onUpdate = ForeignKey.CASCADE,
            ),
        ],
    indices = [Index(value = ["collection_id", "card_id"])],
)
data class CollectionCardCrossRef(
    @ColumnInfo(name = "card_id") val cardId: Uuid,
    @ColumnInfo(name = "collection_id") val collectionId: Uuid,
)

data class CollectionWithCardsAndStyle(
    @Embedded val collection: CollectionEntity,
    @Relation(
        entity = CardEntity::class,
        parentColumn = "collection_id",
        entityColumn = "card_id",
        associateBy = Junction(CollectionCardCrossRef::class),
    )
    val cards: List<CardWithStyle>,
    @Relation(parentColumn = "collection_id", entityColumn = "collection_id")
    val style: CollectionStyleEntity,
)
