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

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import com.composables.core.*
import com.kborowy.cardahoy.theme.*

@Composable
private fun rememberBaseOpenDetent(): SheetDetent {
    return remember {
        SheetDetent("open") { containerHeight, sheetHeight ->
            if (sheetHeight == containerHeight) containerHeight * 0.75f else sheetHeight
        }
    }
}

@Composable
fun BaseBottomSheet(open: Boolean, onClose: () -> Unit, content: @Composable () -> Unit) {

    val openDetent = rememberBaseOpenDetent()

    val sheetState =
        rememberModalBottomSheetState(
            initialDetent = if (open) openDetent else SheetDetent.Hidden,
            detents = listOf(SheetDetent.Hidden, openDetent),
        )

    LaunchedEffect(open) { sheetState.animateTo(if (open) openDetent else SheetDetent.Hidden) }

    ModalBottomSheet(state = sheetState, onDismiss = onClose) {
        Scrim(enter = fadeIn(), exit = fadeOut())
        Sheet(
            modifier =
                Modifier.shadow(
                        Spacing.xs,
                        RoundedCornerShape(topStart = Radius.l, topEnd = Radius.l),
                    )
                    .clip(RoundedCornerShape(topStart = Radius.l, topEnd = Radius.l))
                    .background(Colors.card)
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .imePadding()
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Dragger()
                    Spacer(modifier = Modifier.height(Spacing.xxl))
                }
                content()
            }
        }
    }
}

@Composable
private fun BottomSheetScope.Dragger() {
    DragIndication(
        modifier =
            Modifier.padding(top = 22.dp)
                .background(Colors.cardForeground, RoundedCornerShape(100))
                .width(32.dp)
                .height(4.dp)
    )
}
