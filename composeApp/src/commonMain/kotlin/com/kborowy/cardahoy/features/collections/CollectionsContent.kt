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

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.empty_collections
import cardahoy.composeapp.generated.resources.label_collection_card_quantity
import com.composables.icons.lucide.ArchiveX
import com.composables.icons.lucide.ChevronRight
import com.composables.icons.lucide.Lucide
import com.kborowy.cardahoy.components.IconImage
import com.kborowy.cardahoy.domain.model.CardCollection
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.card.Card
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun CollectionsContent(
    collections: List<CardCollection>,
    onNavigateToCollection: (CardCollection) -> Unit,
    modifier: Modifier = Modifier,
) {

    Column(modifier = modifier) {
        if (collections.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(Spacing.s),
                ) {
                    IconImage(
                        iconVector = Lucide.ArchiveX,
                        color = Colors.foreground.copy(0.5f),
                        size = 64.dp,
                    )
                    Body(
                        text = stringResource(Res.string.empty_collections),
                        align = TextAlign.Center,
                        color = Colors.foreground.copy(alpha = 0.5f),
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(horizontal = Spacing.m),
                verticalArrangement = Arrangement.spacedBy(Spacing.l),
            ) {
                items(items = collections, key = { col -> col.id }) { collection ->
                    CollectionListItem(
                        collection = collection,
                        modifier =
                            Modifier.clickable(onClick = { onNavigateToCollection(collection) }),
                    )
                }
            }
        }
    }
}

@Composable
private fun CollectionListItem(collection: CardCollection, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column {
                Body(text = collection.name, size = TextSize.Large)
                Spacer(modifier = Modifier.height(Spacing.xs))
                Body(
                    color = Colors.foreground.copy(alpha = 0.7f),
                    size = TextSize.Small,
                    text =
                        pluralStringResource(
                            Res.plurals.label_collection_card_quantity,
                            quantity = collection.cards.size,
                            collection.cards.size,
                        ),
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            IconImage(iconVector = Lucide.ChevronRight, color = Colors.foreground, size = 24.dp)
        }
    }
}
