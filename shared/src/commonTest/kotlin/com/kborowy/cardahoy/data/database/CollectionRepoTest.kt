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

import com.kborowy.cardahoy.data.repository.CardsRepository
import com.kborowy.cardahoy.data.repository.CollectionsRepository
import com.kborowy.cardahoy.domain.model.*
import kotlin.test.*
import kotlinx.coroutines.test.runTest

class CollectionRepoTest : RoomDatabaseTest() {

    private lateinit var repo: CollectionsRepository
    private lateinit var cardRepo: CardsRepository

    @BeforeTest
    fun beforeTest() {
        prepare()
        repo = getCollectionRepo()
        cardRepo = getCardsRepo()
    }

    @AfterTest
    fun afterTest() {
        teardown()
    }

    @Test
    fun creates_updates_removes_collection() = runTest {
        var collection =
            repo.create(
                "my collections",
                style = CardCollectionStyle(backgroundColorArgb = 0, icon = null),
            )
        assertEquals(collection.name, "my collections")
        assertEquals(collection.style.backgroundColorArgb, 0)

        collection = repo.update(collection.id, name = "my new name")
        assertEquals(collection.name, "my new name")

        collection =
            repo.update(
                collection.id,
                style = CardCollectionStyle(backgroundColorArgb = 123, icon = null),
            )
        assertEquals(collection.style.backgroundColorArgb, 123)

        repo.remove(collection.id)
        assertNull(repo.getById(collection.id))
    }

    @Test
    fun adds_and_removes_cards_from_collection() = runTest {
        var collection =
            repo.create(
                "collection",
                style = CardCollectionStyle(backgroundColorArgb = 0, icon = null),
            )
        assertEquals(collection.cards.size, 0)
        val card1 =
            cardRepo.createCard(
                name = "my card",
                barcode = emptyBarcode(),
                style = emptyCardStyle(),
            )

        val card2 =
            cardRepo.createCard(
                name = "my card 2",
                barcode = emptyBarcode(),
                style = emptyCardStyle(),
            )

        collection = repo.addCards(collection.id, card1.id, card2.id)
        assertEquals(2, collection.cards.size)

        collection = repo.removeCard(collection.id, card1.id)
        assertEquals(1, collection.cards.size)
        assertEquals(card2.name, collection.cards.first().name)
        assertEquals(card2.id, collection.cards.first().id)
    }

    @Test
    fun updates_cards_from_collection() = runTest {
        var collection =
            repo.create(
                "collection 1",
                style = CardCollectionStyle(backgroundColorArgb = 0, icon = null),
            )
        assertEquals(collection.cards.size, 0)
        val card1 =
            cardRepo.createCard(
                name = "my card",
                barcode = emptyBarcode(),
                style = emptyCardStyle(),
            )

        val card2 =
            cardRepo.createCard(
                name = "my card 2",
                barcode = emptyBarcode(),
                style = emptyCardStyle(),
            )

        val card3 =
            cardRepo.createCard(
                name = "my card 3",
                barcode = emptyBarcode(),
                style = emptyCardStyle(),
            )

        collection = repo.addCards(collection.id, card1.id, card2.id, card3.id)
        assertEquals(3, collection.cards.size)

        collection =
            repo.update(
                collection.id,
                name = "my new collection",
                style =
                    CardCollectionStyle(
                        backgroundColorArgb = 123,
                        icon = Icon(name = IconName.BANKNOTE, colorArgb = 666),
                    ),
                cards = listOf(card1, card3),
            )

        assertEquals(2, collection.cards.size)
        assertEquals("my new collection", collection.name)
        assertEquals(Icon(name = IconName.BANKNOTE, colorArgb = 666), collection.style.icon)
        assertEquals(123, collection.style.backgroundColorArgb)
    }
}

private fun emptyBarcode() = Barcode(type = BarcodeType.CODE_128, value = "", displayValue = "")

private fun emptyCardStyle() = CardStyle(0, 0, icon = null)
