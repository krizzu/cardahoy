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
package com.kborowy.cardahoy.ui.multi_select

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Square
import com.composables.icons.lucide.SquareCheck
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.s
import com.kborowy.cardahoy.ui.typography.Body

interface Selectable {
    val title: String
    val id: String
}

@Composable
fun <T : Selectable> MultiSelect(
    selectable: List<T>,
    selected: List<T>,
    add: (T) -> Unit,
    remove: (T) -> Unit,
    modifier: Modifier = Modifier,
    textColor: Color = Colors.foreground,
    checkboxColor: Color = Colors.foreground,
    spacing: Spacing = Spacing.M,
) {

    fun toggleSelection(item: T) {
        if (selected.contains(item)) {
            remove(item)
        } else {
            add(item)
        }
    }

    LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(spacing.value)) {
        items(items = selectable, key = { it.id }) {
            ItemSelection(
                it,
                selected = selected.contains(it),
                modifier = Modifier.fillMaxWidth(),
                textColor = textColor,
                checkboxColor = checkboxColor,
                onClick = { toggleSelection(it) },
            )
        }
    }
}

@Composable
private fun ItemSelection(
    selection: Selectable,
    selected: Boolean,
    textColor: Color,
    checkboxColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier.clickable(onClick = onClick, indication = null, interactionSource = null),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box {
            Image(
                if (selected) Lucide.SquareCheck else Lucide.Square,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                colorFilter =
                    ColorFilter.tint(
                        if (selected) checkboxColor else checkboxColor.copy(alpha = 0.5f)
                    ),
            )
        }
        Spacer(modifier = Modifier.width(Spacing.s))
        Body(text = selection.title, color = textColor)
    }
}

@Composable
fun <T : Selectable> rememberSelectables(initial: () -> List<T>): Selectables<T> {
    return remember { Selectables(initial()) }
}

@Composable
fun <T : Selectable> rememberSelectables(initial: List<T>): Selectables<T> {
    return remember { Selectables(initial) }
}

@Stable
class Selectables<T : Selectable>(initial: List<T>) {
    private val selectables = SnapshotStateList<T>().also { it.addAll(initial) }

    val list by derivedStateOf { selectables.toList() }

    fun add(item: T) {
        if (!selectables.contains(item)) {
            selectables.add(item)
        }
    }

    fun remove(item: T) {
        if (selectables.contains(item)) {
            selectables.remove(item)
        }
    }
}
