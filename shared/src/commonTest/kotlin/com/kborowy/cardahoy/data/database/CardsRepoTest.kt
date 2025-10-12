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

import app.cash.turbine.test
import com.kborowy.cardahoy.data.repository.CardsRepository
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.domain.model.BarcodeType
import com.kborowy.cardahoy.domain.model.CardStyle
import kotlin.test.*
import kotlinx.coroutines.test.runTest

class CardsRepoTest : RoomDatabaseTest() {
    private lateinit var repo: CardsRepository

    @BeforeTest
    fun beforeTest() {
        prepare()
        repo = getCardsRepo()
    }

    @AfterTest
    fun afterTest() {
        teardown()
    }

    @Test
    fun cards_creation() = runTest {
        val card =
            repo.createCard(
                name = "my card",
                barcode = Barcode(type = BarcodeType.CODE_128, value = "", displayValue = ""),
                style = CardStyle(backgroundArgb = 0, fontColorArgb = 0, icon = null),
            )
        assertEquals(card.name, "my card")
        assertNotNull(card.style)
        assertNotNull(card.barcode)
    }

    @Test
    fun updates_card_with_new_properties() = runTest {
        var card =
            repo.createCard(
                name = "my card",
                barcode = Barcode(type = BarcodeType.CODE_128, value = "", displayValue = ""),
                style = CardStyle(backgroundArgb = 0, fontColorArgb = 0, icon = null),
            )

        card = repo.updateCard(cardId = card.id, name = "another name")
        assertEquals("another name", card.name)
        assertEquals(
            Barcode(type = BarcodeType.CODE_128, value = "", displayValue = ""),
            card.barcode,
        )

        card =
            repo.updateCard(
                cardId = card.id,
                barcode =
                    Barcode(
                        type = BarcodeType.QR_CODE,
                        value = "qr-code",
                        displayValue = "qr-display",
                    ),
            )

        assertEquals("another name", card.name)
        assertEquals(
            Barcode(type = BarcodeType.QR_CODE, value = "qr-code", displayValue = "qr-display"),
            card.barcode,
        )
    }

    @Test
    fun `adds card to favorite and removes it`() = runTest {
        val card =
            repo.createCard(
                name = "my card fav",
                barcode = Barcode(type = BarcodeType.CODE_128, value = "", displayValue = ""),
                style = CardStyle(backgroundArgb = 0, fontColorArgb = 0, icon = null),
            )

        repo.addCardToFavorite(card)
        repo.addCardToFavorite(card)

        repo.getFavoriteCards().test {
            val items = awaitItem()
            assertEquals(1, items.size)
            assertEquals(card.id, items.first().id)
        }

        repo.removeCardFromFavorite(card)
        repo.removeCardFromFavorite(card)

        repo.getFavoriteCards().test {
            val items = awaitItem()
            assertEquals(0, items.size)
        }
    }
}
