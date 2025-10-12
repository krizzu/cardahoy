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
package com.kborowy.cardahoy.features.modify_card.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kborowy.cardahoy.components.BaseBottomSheet
import com.kborowy.cardahoy.components.IconImage
import com.kborowy.cardahoy.domain.model.IconName
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun IconSelectBottomSheet(open: Boolean, onClose: () -> Unit, onSelect: (IconName) -> Unit) {

    fun select(icon: IconName) {
        onSelect(icon)
        onClose()
    }

    BaseBottomSheet(open = open, onClose = onClose) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(Spacing.m),
            horizontalArrangement = Arrangement.spacedBy(Spacing.m),
            modifier = Modifier.padding(horizontal = Spacing.l),
        ) {
            items(IconName.entries.toTypedArray(), key = { it.name }) { name ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier =
                        Modifier.height(IntrinsicSize.Min)
                            .border(
                                width = 1.dp,
                                color = Colors.border,
                                shape = RoundedCornerShape(Radius.m),
                            )
                            .clip(RoundedCornerShape(Radius.m))
                            .clickable(onClick = { select(name) })
                            .padding(Spacing.s),
                ) {
                    IconImage(icon = name, size = 32.dp, color = Colors.foreground)
                    Body(
                        text = name.name.lowercase().replace("_", " "),
                        color = Colors.foreground,
                        align = TextAlign.Center,
                        size = TextSize.Small,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun Sheet() {
    IconSelectBottomSheet(open = true, onClose = {}, onSelect = {})
}
