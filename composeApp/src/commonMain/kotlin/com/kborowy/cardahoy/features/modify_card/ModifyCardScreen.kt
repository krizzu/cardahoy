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
package com.kborowy.cardahoy.features.modify_card

import androidx.compose.foundation.layout.*
import androidx.compose.material.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.card_not_found
import cardahoy.composeapp.generated.resources.edit_card
import cardahoy.composeapp.generated.resources.loading
import com.kborowy.cardahoy.components.NavHeader
import com.kborowy.cardahoy.data.repository.CardsRepository
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.domain.model.CardStyle
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.ui.typography.Body
import kotlin.uuid.Uuid
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource

@Composable
fun ModifyCardScreen(cardId: Uuid, repo: CardsRepository, navigateToCards: () -> Unit) {
    val scope = rememberCoroutineScope()
    var ready by remember { mutableStateOf(false) }
    var cardToEdit by remember { mutableStateOf<Card?>(null) }

    fun saveCard(cardName: String, style: CardStyle) {
        cardToEdit?.let { card ->
            scope.launch {
                repo.updateCard(cardId = card.id, name = cardName, style = style)
                navigateToCards()
            }
        }
    }

    LaunchedEffect(Unit) {
        cardToEdit = repo.getCard(cardId = cardId)
        ready = true
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            NavHeader(title = stringResource(Res.string.edit_card), backAction = navigateToCards)
        },
        backgroundColor = Colors.background,
    ) { screenPadding ->
        Box(modifier = Modifier.padding(screenPadding).fillMaxSize()) {
            when {
                !ready ->
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Body(stringResource(Res.string.loading))
                    }
                cardToEdit != null -> {
                    val card = cardToEdit!!
                    ModifyCardContent(
                        initialCardName = card.name,
                        initialStyle = card.style,
                        barcode = card.barcode,
                        onSaveCard = ::saveCard,
                    )
                }
                else ->
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Body(stringResource(Res.string.card_not_found))
                    }
            }
        }
    }
}
