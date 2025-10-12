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
package com.kborowy.cardahoy.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.IconButton
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.ArrowLeft
import com.composables.icons.lucide.Lucide
import com.kborowy.cardahoy.domain.model.IconName
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.TextSize
import com.kborowy.cardahoy.theme.m
import com.kborowy.cardahoy.ui.typography.Header
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun NavHeader(
    title: String?,
    backgroundColor: Color = Colors.background,
    backAction: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    TopAppBar(
        windowInsets = WindowInsets.statusBars,
        elevation = 0.dp,
        navigationIcon =
            if (backAction != null) {
                {
                    IconButton(onClick = backAction) {
                        Image(
                            Lucide.ArrowLeft,
                            contentDescription = "back button",
                            modifier = Modifier.size(26.dp),
                        )
                    }
                }
            } else null,
        backgroundColor = backgroundColor,
        title = {
            if (title != null) {
                Header(text = title, size = TextSize.HeaderSmall)
            }
        },
        actions = actions,
    )
}

@Preview
@Composable
private fun NavHeaderPreview() {
    Column(
        modifier = Modifier.background(Colors.muted).padding(Spacing.m),
        verticalArrangement = Arrangement.spacedBy(Spacing.m),
    ) {
        NavHeader(title = "Screen with back")
        NavHeader(title = "Screen title", backAction = {})
        NavHeader(title = "Screen with action", actions = { IconImage(icon = IconName.WIFI) })
        NavHeader(
            title = "back with action",
            backAction = {},
            actions = { IconImage(icon = IconName.WIFI) },
        )
    }
}
