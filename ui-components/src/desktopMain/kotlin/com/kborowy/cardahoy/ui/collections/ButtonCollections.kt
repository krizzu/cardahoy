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
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.*
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.m
import com.kborowy.cardahoy.theme.s
import com.kborowy.cardahoy.ui.buttons.ButtonDestructive
import com.kborowy.cardahoy.ui.buttons.ButtonGhost
import com.kborowy.cardahoy.ui.buttons.ButtonIcon
import com.kborowy.cardahoy.ui.buttons.ButtonLink
import com.kborowy.cardahoy.ui.buttons.ButtonPrimary

@Composable
internal fun ButtonCollections() {
    Column(
        modifier =
            Modifier.fillMaxSize()
                .horizontalScroll(rememberScrollState())
                .background(Colors.background)
                .padding(4.dp),
        verticalArrangement = Arrangement.spacedBy(Spacing.s),
    ) {
        ButtonPrimary(text = "Button Primary", onClick = {})
        ButtonPrimary(text = "Button Primary icon", icon = Lucide.Hourglass, onClick = {})
        ButtonPrimary(text = "Button Primary disabled", disabled = true, onClick = {})

        Spacer(modifier = Modifier.height(Spacing.m))

        ButtonGhost(text = "Button Ghost", onClick = {})
        ButtonGhost(text = "Button Ghost icon", icon = Lucide.Speech, onClick = {})
        ButtonGhost(text = "Button Ghost disabled", disabled = true, onClick = {})

        Spacer(modifier = Modifier.height(Spacing.m))

        ButtonLink(text = "Button Link", onClick = {})
        ButtonLink(text = "Button Link icon", icon = Lucide.Grape, onClick = {})
        ButtonLink(text = "Button Link disabled", disabled = true, onClick = {})

        Spacer(modifier = Modifier.height(Spacing.m))

        ButtonDestructive(text = "Button Destructive", onClick = {})
        ButtonDestructive(text = "Button Destructive icon", icon = Lucide.Trash2, onClick = {})
        ButtonDestructive(text = "Button Destructive disabled", disabled = true, onClick = {})

        Spacer(modifier = Modifier.height(Spacing.m))

        ButtonIcon(icon = Lucide.Trash2, color = Colors.destructive, onClick = {})
        ButtonIcon(icon = Lucide.Mail, onClick = {}, borderColor = Colors.background)
        ButtonIcon(icon = Lucide.Camera, onClick = {}, color = Colors.primary)
    }
}
