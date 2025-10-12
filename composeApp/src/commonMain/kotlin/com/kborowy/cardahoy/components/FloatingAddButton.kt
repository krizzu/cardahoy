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
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Plus
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun FloatingAddButton(onClick: () -> Unit, text: String, modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier =
            modifier
                .clip(RoundedCornerShape(Radius.m))
                .clickable { onClick() }
                .background(Colors.accent)
                .padding(horizontal = Spacing.l, vertical = Spacing.m),
    ) {
        Image(
            imageVector = Lucide.Plus,
            contentDescription = null,
            modifier = Modifier.size(Spacing.l),
            colorFilter = ColorFilter.tint(Colors.accentForeground),
        )
        Spacer(modifier = Modifier.width(Spacing.xs))
        Body(text = text, color = Colors.accentForeground)
    }
}

@Preview
@Composable
private fun FloatingAddButtonPreview() {
    FloatingAddButton(onClick = {}, text = "Preview FAB")
}
