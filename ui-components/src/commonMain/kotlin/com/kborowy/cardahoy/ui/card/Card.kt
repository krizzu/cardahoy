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
package com.kborowy.cardahoy.ui.card

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.kborowy.cardahoy.theme.Colors
import com.kborowy.cardahoy.theme.Radius
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.m

@Composable
fun Card(
    modifier: Modifier = Modifier,
    spacing: Spacing = Spacing.M,
    padding: PaddingValues = PaddingValues(Spacing.m),
    header: (@Composable () -> Unit)? = null,
    footer: (@Composable () -> Unit)? = null,
    content: (@Composable () -> Unit),
) {
    Column(
        modifier =
            modifier
                .border(width = 1.dp, color = Colors.border, shape = RoundedCornerShape(Radius.m))
                .clip(RoundedCornerShape(Radius.m))
                .background(Colors.card)
                .padding(padding),
        verticalArrangement = Arrangement.spacedBy(spacing.value),
    ) {
        header?.invoke()

        content()

        footer?.invoke()
    }
}
