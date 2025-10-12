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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.TextSize
import com.kborowy.cardahoy.theme.m
import com.kborowy.cardahoy.ui.typography.Body
import com.kborowy.cardahoy.ui.typography.Header

@Composable
internal fun TypographyCollections() {
    Column(
        modifier =
            Modifier.fillMaxSize()
                .background(Colors.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Spacing.m),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ComponentDisplay(title = "Body") { text, bold -> Body(text = text, bold = bold) }
        ComponentDisplay(title = "Body XSmall") { text, bold ->
            Body(text = text, bold = bold, size = TextSize.XSmall)
        }
        ComponentDisplay(title = "Body Small") { text, bold ->
            Body(text = text, bold = bold, size = TextSize.Small)
        }
        ComponentDisplay(title = "Body Large") { text, bold ->
            Body(text = text, bold = bold, size = TextSize.Large)
        }

        ComponentDisplay(title = "Header") { text, bold -> Header(text = text, bold = bold) }
        ComponentDisplay(title = "Header small") { text, bold ->
            Header(text = text, bold = bold, size = TextSize.HeaderSmall)
        }
        ComponentDisplay(title = "Header large") { text, bold ->
            Header(text = text, bold = bold, size = TextSize.HeaderLarge)
        }
    }
}

@Composable
private fun ComponentDisplay(
    title: String,
    component: @Composable (text: String, bold: Boolean) -> Unit,
) {
    Text(title, color = Color.DarkGray, textDecoration = TextDecoration.Underline)
    component(
        "Regular weight text. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.",
        false,
    )
    Spacer(modifier = Modifier.height(4.dp))
    component(
        "Bold weight text. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.",
        true,
    )
    Divider(modifier = Modifier.padding(vertical = 16.dp))
}
