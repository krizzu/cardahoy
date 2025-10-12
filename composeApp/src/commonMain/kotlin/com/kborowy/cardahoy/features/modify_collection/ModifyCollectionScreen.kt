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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cardahoy.composeapp.generated.resources.*
import com.kborowy.cardahoy.components.ConfirmationDialog
import com.kborowy.cardahoy.components.NavHeader
import com.kborowy.cardahoy.components.loading.LoadingIconAnim
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.domain.model.CardCollection
import com.kborowy.cardahoy.domain.model.CardCollectionStyle
import com.kborowy.cardahoy.features.modify_collection.components.RemoveCollectionNavAction
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.TextSize
import com.kborowy.cardahoy.ui.typography.Body
import kotlin.uuid.Uuid
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.koin.core.parameter.parametersOf

@Composable
fun ModifyCollectionScreen(
    collectionId: Uuid,
    navigateToCollectionList: () -> Unit,
    viewModel: CollectionViewModel = koinInject { parametersOf(collectionId) },
) {

    val uiState by viewModel.state.collectAsStateWithLifecycle()
    var collectionToDelete by remember { mutableStateOf<CardCollection?>(null) }
    var deleteModalOpen by remember { mutableStateOf(false) }

    fun removeCollection(collection: CardCollection) {
        viewModel.removeCollection(collectionId = collection.id)
        deleteModalOpen = false
        collectionToDelete = null
        navigateToCollectionList()
    }

    fun saveCollection(name: String, style: CardCollectionStyle, cards: List<Card>) {
        viewModel.updateCollection(collectionId, name = name, style = style, cards)
        navigateToCollectionList()
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        backgroundColor = Colors.background,
        topBar = {
            NavHeader(
                backAction = navigateToCollectionList,
                title = stringResource(Res.string.collection_details),
                actions = {
                    if (uiState is UiState.Success) {
                        RemoveCollectionNavAction(
                            onClick = {
                                collectionToDelete = (uiState as UiState.Success).collection
                                deleteModalOpen = true
                            }
                        )
                    }
                },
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
                if (state.collection == null) {
                    Box(
                        modifier = Modifier.padding(screenPadding).fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Body(stringResource(Res.string.error_collection_not_found))
                    }
                } else {
                    ModifyCollectionContent(
                        collection = state.collection,
                        onSave = ::saveCollection,
                        availableCards = state.allCards,
                        modifier = Modifier.padding(screenPadding),
                    )
                }
            }
        }
    }

    val title = stringResource(Res.string.remove_collection)
    val description =
        collectionToDelete?.let {
            pluralStringResource(
                Res.plurals.label_confirm_deletion_message,
                it.cards.size,
                it.cards.size,
            )
        } ?: ""
    ConfirmationDialog(
        visible = deleteModalOpen,
        title = title,
        description = description,
        onConfirm = { removeCollection(collectionToDelete!!) },
        onClose = { deleteModalOpen = false },
    )
}
