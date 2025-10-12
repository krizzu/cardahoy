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
package com.kborowy.cardahoy.ui.collections

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.GripVertical
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.SlidersHorizontal
import com.composables.icons.lucide.Trash2
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.TextSize
import com.kborowy.cardahoy.theme.s
import com.kborowy.cardahoy.ui.segment_control.SegmentControl
import com.kborowy.cardahoy.ui.segment_control.SegmentTab
import com.kborowy.cardahoy.ui.typography.Body

@Composable
internal fun SegmentControlCollection() {
    Column(
        modifier =
            Modifier.fillMaxSize()
                .horizontalScroll(rememberScrollState())
                .background(Colors.background)
                .padding(4.dp),
        verticalArrangement = Arrangement.spacedBy(Spacing.s),
    ) {
        val available = remember { listOf("Page 1", "Page 2", "Page 3") }
        var selected by remember { mutableStateOf(available.first()) }

        SegmentControl {
            SegmentTab(
                active = selected == available[0],
                title = available[0],
                onClick = { selected = available[0] },
                icon = Lucide.Trash2,
            )
            SegmentTab(
                active = selected == available[1],
                title = available[1],
                onClick = { selected = available[1] },
                icon = Lucide.SlidersHorizontal,
            )
            SegmentTab(
                active = selected == available[2],
                title = available[2],
                onClick = { selected = available[2] },
                icon = Lucide.GripVertical,
            )
        }

        Body("selected: $selected", size = TextSize.Large)
    }
}
