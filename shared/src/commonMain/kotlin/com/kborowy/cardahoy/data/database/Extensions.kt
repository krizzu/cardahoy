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

import com.kborowy.cardahoy.domain.model.*
import kotlin.uuid.Uuid

internal fun CollectionWithCardsAndStyle.toCollection(): CardCollection {
    require(style.collectionId == collection.collectionId) {
        "collection id does not match style's collection id"
    }

    val style =
        CardCollectionStyle(
            backgroundColorArgb = style.backgroundColorArgb,
            icon = style.iconName?.let { Icon(name = it, colorArgb = style.iconColor!!) },
        )

    return CardCollection(
        id = collection.collectionId,
        name = collection.name,
        cards = cards.map(CardWithStyle::toCard),
        style = style,
    )
}

internal fun CardCollectionStyle.toEntity(collectionId: Uuid): CollectionStyleEntity =
    CollectionStyleEntity(
        collectionId = collectionId,
        backgroundColorArgb = this.backgroundColorArgb,
        iconName = this.icon?.name,
        iconColor = this.icon?.colorArgb,
    )

internal fun CardWithStyle.toCard() =
    Card(
        id = card.cardId,
        name = card.name,
        barcode =
            Barcode(
                type = card.barcodeType,
                value = card.barcodeValue,
                displayValue = card.barcodeDisplay,
            ),
        style =
            CardStyle(
                backgroundArgb = style.backgroundColorArgb,
                fontColorArgb = style.fontColorArgb,
                icon = style.iconName?.let { Icon(name = it, colorArgb = style.iconColor!!) },
            ),
    )

internal fun CardStyle.toEntity(id: Uuid) =
    CardStyleEntity(
        cardId = id,
        backgroundColorArgb = this.backgroundArgb,
        fontColorArgb = this.fontColorArgb,
        iconName = this.icon?.name,
        iconColor = this.icon?.colorArgb,
    )
