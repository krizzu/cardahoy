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
package com.kborowy.cardahoy.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kborowy.cardahoy.ui.collections.ButtonCollections
import com.kborowy.cardahoy.ui.collections.CardCollections
import com.kborowy.cardahoy.ui.collections.InputCollections
import com.kborowy.cardahoy.ui.collections.MultiSelectCollection
import com.kborowy.cardahoy.ui.collections.SegmentControlCollection
import com.kborowy.cardahoy.ui.collections.TypographyCollections

enum class UiCollection {
    Typography,
    Buttons,
    Inputs,
    Cards,
    SegmentControl,
    MultiSelect,
}

@Composable
fun UiCollectionApp() {
    var selected by remember { mutableStateOf<UiCollection?>(null) }

    if (selected == null) {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            item { Text("UI components", fontSize = 24.sp) }

            items(items = UiCollection.entries.toList(), key = { it.name }) { element ->
                Button(onClick = { selected = element }) { Text(element.name) }
            }
        }
    } else {
        Column {
            Button(onClick = { selected = null }) { Text("Back") }
            Spacer(modifier = Modifier.height(4.dp))

            when (selected!!) {
                UiCollection.Buttons -> ButtonCollections()
                UiCollection.Typography -> TypographyCollections()
                UiCollection.Inputs -> InputCollections()
                UiCollection.Cards -> CardCollections()
                UiCollection.SegmentControl -> SegmentControlCollection()
                UiCollection.MultiSelect -> MultiSelectCollection()
            }
        }
    }
}
