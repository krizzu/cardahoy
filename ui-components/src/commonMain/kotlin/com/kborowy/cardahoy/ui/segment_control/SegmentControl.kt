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
package com.kborowy.cardahoy.ui.segment_control

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.Body

class SegmentControlScope

@Composable
fun SegmentControl(
    modifier: Modifier = Modifier,
    content: @Composable SegmentControlScope.() -> Unit,
) {

    val scope = remember { SegmentControlScope() }

    Row(
        modifier =
            modifier
                .clip(RoundedCornerShape(Radius.m))
                .background(Colors.muted)
                .padding(vertical = Spacing.s, horizontal = Spacing.s),
        horizontalArrangement = Arrangement.spacedBy(Spacing.s),
    ) {
        content(scope)
    }
}

@Composable
fun SegmentControlScope.SegmentTab(
    active: Boolean,
    title: String,
    onClick: () -> Unit,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .clip(RoundedCornerShape(Radius.m))
                .background(if (active) Colors.background else Color.Unspecified)
                .clickable(onClick = onClick, indication = null, interactionSource = null)
                .padding(Spacing.s)
    ) {
        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
        ) {
            if (icon != null) {
                Image(imageVector = icon, modifier = Modifier.size(16.dp), contentDescription = "")
            }
            Body(text = title, color = Colors.foreground, size = TextSize.Small)
        }
    }
}
