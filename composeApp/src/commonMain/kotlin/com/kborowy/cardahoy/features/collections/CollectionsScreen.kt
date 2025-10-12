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
package com.kborowy.cardahoy.features.collections

import androidx.compose.foundation.layout.*
import androidx.compose.material.FabPosition
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.add_collection
import cardahoy.composeapp.generated.resources.collections
import com.kborowy.cardahoy.components.FloatingAddButton
import com.kborowy.cardahoy.components.NavHeader
import com.kborowy.cardahoy.components.loading.LoadingIconAnim
import com.kborowy.cardahoy.theme.Colors
import kotlin.uuid.Uuid
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CollectionsScreen(
    navigateBack: () -> Unit,
    navigateToCollection: (Uuid) -> Unit,
    navigateToCreateCollection: () -> Unit,
    viewModel: CollectionsViewModel = koinViewModel(),
) {

    val uiState by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { NavHeader(stringResource(Res.string.collections), backAction = navigateBack) },
        contentWindowInsets = WindowInsets.safeDrawing,
        backgroundColor = Colors.background,
        floatingActionButton = {
            FloatingAddButton(
                onClick = navigateToCreateCollection,
                text = stringResource(Res.string.add_collection),
            )
        },
        floatingActionButtonPosition = FabPosition.End,
    ) { screenPadding ->
        when (val state = uiState) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(screenPadding),
                    contentAlignment = Alignment.Center,
                ) {
                    LoadingIconAnim()
                }
            }
            is UiState.Success -> {
                CollectionsContent(
                    collections = state.collections,
                    onNavigateToCollection = { navigateToCollection(it.id) },
                    modifier = Modifier.fillMaxSize().padding(screenPadding),
                )
            }
        }
    }
}
