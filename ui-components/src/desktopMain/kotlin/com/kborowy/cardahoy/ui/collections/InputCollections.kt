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
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.s
import com.kborowy.cardahoy.ui.inputs.TextInput
import com.kborowy.cardahoy.ui.inputs.TextInputGhost

@Composable
internal fun InputCollections() {
    Column(
        modifier = Modifier.fillMaxSize().background(Colors.background).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(Spacing.s),
    ) {
        var input1 by remember { mutableStateOf("") }
        TextInput(
            value = input1,
            onChange = { input1 = it },
            textColor = Color.White,
            error = if (input1.length < 5) "the input is too short" else null,
            label = "First name",
            placeholder = "Enter your name",
        )
        Spacer(modifier = Modifier.height(20.dp))
        var input2 by remember { mutableStateOf("") }
        Box(modifier = Modifier.background(Color.Green).padding(8.dp)) {
            TextInputGhost(
                value = input2,
                textColor = Color.White,
                textAlign = TextAlign.Center,
                onChange = { input2 = it },
                placeholder = "enter the name",
            )
        }
    }
}
