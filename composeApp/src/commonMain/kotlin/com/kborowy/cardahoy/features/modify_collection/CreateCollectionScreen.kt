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

import androidx.compose.foundation.layout.*
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.collection_details
import com.kborowy.cardahoy.components.NavHeader
import com.kborowy.cardahoy.components.loading.LoadingIconAnim
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.domain.model.CardCollectionStyle
import com.kborowy.cardahoy.domain.model.Icon
import com.kborowy.cardahoy.domain.model.IconName
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.TextSize
import com.kborowy.cardahoy.ui.typography.Body
import com.kborowy.cardahoy.utils.random
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf

@Composable
fun CreateCollectionScreen(
    navigateToCollectionList: () -> Unit,
    viewModel: CollectionViewModel = koinInject { parametersOf(null) },
) {

    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()

    fun createCollection(name: String, style: CardCollectionStyle, cards: List<Card>) {
        scope.launch {
            viewModel.createCollection(name, style, cards)
            navigateToCollectionList()
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        backgroundColor = Colors.background,
        topBar = {
            NavHeader(
                backAction = navigateToCollectionList,
                title = stringResource(Res.string.collection_details),
            )
        },
    ) { screenPadding ->
        when (val state = uiState) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier.padding(screenPadding).fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    LoadingIconAnim()
                }
            }
            is UiState.Error -> {
                Box(
                    modifier = Modifier.padding(screenPadding).fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    Body(state.message, size = TextSize.Large, color = Colors.destructive)
                }
            }
            is UiState.Success -> {
                ModifyCollectionContent(
                    collectionName = "",
                    style = CardCollectionStyle.random(),
                    collectionCards = listOf(),
                    availableCards = state.allCards,
                    onSave = ::createCollection,
                    modifier = Modifier.padding(screenPadding),
                )
            }
        }
    }
}

private fun CardCollectionStyle.Companion.random(): CardCollectionStyle {
    val bg = Color.random()
    return CardCollectionStyle(
        backgroundColorArgb = bg.toArgb(),
        icon = Icon(name = IconName.SHOPPING_BAG, colorArgb = Color.random().toArgb()),
    )
}
