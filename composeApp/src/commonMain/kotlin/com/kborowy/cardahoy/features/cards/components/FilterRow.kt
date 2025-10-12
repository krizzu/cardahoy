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
package com.kborowy.cardahoy.features.cards.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.all_cards
import cardahoy.composeapp.generated.resources.collection
import cardahoy.composeapp.generated.resources.favorite_cards
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.SlidersHorizontal
import com.kborowy.cardahoy.features.cards.CardFilter
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.m
import com.kborowy.cardahoy.ui.buttons.ButtonIcon
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.resources.stringResource

@Composable
fun FilterRow(filter: CardFilter, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        val title =
            when (filter) {
                is CardFilter.All -> stringResource(Res.string.all_cards)
                is CardFilter.Favorite -> stringResource(Res.string.favorite_cards)
                is CardFilter.Collections -> stringResource(Res.string.collection)
            }

        ButtonIcon(icon = Lucide.SlidersHorizontal, borderColor = Colors.input, onClick = onClick)
        Spacer(modifier = Modifier.width(Spacing.m))
        Body(title)
    }
}
