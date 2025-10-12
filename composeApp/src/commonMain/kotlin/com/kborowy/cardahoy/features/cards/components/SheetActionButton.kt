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

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Video
import com.kborowy.cardahoy.components.IconImage
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun SheetActionButton(
    text: String,
    onClick: () -> Unit,
    iconVector: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier =
            modifier.clip(RoundedCornerShape(Radius.m)).clickable(onClick = onClick).padding(4.dp),
    ) {
        IconImage(
            iconVector = iconVector,
            color = color,
            size = 25.dp,
            modifier =
                Modifier.clip(CircleShape).background(color.copy(alpha = 0.3f)).padding(Spacing.s),
        )
        Spacer(modifier = Modifier.height(Spacing.xs))
        Body(text = text, color = color, size = TextSize.Small)
    }
}

@Preview
@Composable
private fun SheetActionButtonPreview() {
    Box(modifier = Modifier.fillMaxSize().background(Color.White)) {
        SheetActionButton(
            text = "My text",
            onClick = {},
            iconVector = Lucide.Video,
            color = Colors.cardForeground,
        )
    }
}
