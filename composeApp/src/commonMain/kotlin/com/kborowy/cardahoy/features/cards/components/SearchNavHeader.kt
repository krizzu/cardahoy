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

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.cancel
import cardahoy.composeapp.generated.resources.find_card
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Search
import com.kborowy.cardahoy.components.IconImage
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.s
import com.kborowy.cardahoy.ui.buttons.ButtonLink
import com.kborowy.cardahoy.ui.inputs.TextInput
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun SearchNavHeader(
    value: String,
    onUpdate: (String) -> Unit,
    onCancel: () -> Unit,
    backgroundColor: Color = Colors.background,
) {
    val focus = LocalFocusManager.current

    TopAppBar(
        windowInsets = WindowInsets.statusBars,
        elevation = 0.dp,
        backgroundColor = backgroundColor,
        modifier = Modifier.padding(horizontal = Spacing.s),
    ) {
        TextInput(
            value = value,
            onChange = onUpdate,
            modifier = Modifier.weight(1f),
            placeholder = stringResource(Res.string.find_card),
            keyboardActions = KeyboardActions(onDone = { focus.clearFocus() }),
            leftIcon = {
                IconImage(iconVector = Lucide.Search, size = 18.dp, color = Colors.cardForeground)
            },
        )
        Spacer(modifier = Modifier.width(Spacing.s))

        ButtonLink(
            stringResource(Res.string.cancel),
            color = Colors.foreground,
            onClick = onCancel,
            modifier = Modifier.requiredWidthIn(max = 80.dp),
        )
    }
}

@Preview
@Composable
private fun PreviewSearchNavHeader() {
    SearchNavHeader("search test", {}, onCancel = {})
}
