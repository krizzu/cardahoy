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

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.add_card
import com.kborowy.cardahoy.components.NavHeader
import com.kborowy.cardahoy.data.repository.CardsRepository
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.domain.model.CardStyle
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.utils.random
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource

@Composable
fun CreateCardScreen(barcode: Barcode, repo: CardsRepository, navigateToCards: () -> Unit) {
    val scope = rememberCoroutineScope()

    fun saveNewCard(cardName: String, cardStyle: CardStyle) {
        scope.launch {
            repo.createCard(name = cardName, barcode = barcode, style = cardStyle)
            navigateToCards()
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        backgroundColor = Colors.background,
        topBar = {
            NavHeader(backAction = navigateToCards, title = stringResource(Res.string.add_card))
        },
    ) { screenPadding ->
        ModifyCardContent(
            initialCardName = "",
            initialStyle =
                CardStyle(
                    backgroundArgb = Color.random().toArgb(),
                    fontColorArgb = Color.random().toArgb(),
                    icon = null,
                ),
            onSaveCard = ::saveNewCard,
            barcode = barcode,
            modifier = Modifier.padding(screenPadding).fillMaxSize(),
        )
    }
}
