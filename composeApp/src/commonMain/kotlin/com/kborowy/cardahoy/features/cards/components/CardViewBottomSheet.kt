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

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.rememberSplineBasedDecay
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.composables.core.*
import com.kborowy.cardahoy.domain.model.Card
import com.kborowy.cardahoy.theme.Colors

@Composable
fun CardViewBottomSheet(
    visibleCard: Card?,
    onClose: () -> Unit,
    content: @Composable (card: Card) -> Unit,
) {

    var card by remember { mutableStateOf(visibleCard) }

    val openDetent = remember {
        SheetDetent("opened") { containerHeight, sheetHeight ->
            if (sheetHeight == containerHeight) containerHeight * 0.75f else sheetHeight
        }
    }

    val sheetState =
        rememberModalBottomSheetState(
            initialDetent = SheetDetent.Hidden,
            detents = listOf(SheetDetent.Hidden, openDetent),
        )

    LaunchedEffect(visibleCard) {
        if (visibleCard != null) {
            card = visibleCard
            sheetState.animateTo(openDetent)
        } else {
            sheetState.animateTo(SheetDetent.Hidden)
        }
    }

    LaunchedEffect(sheetState.currentDetent) {
        if (sheetState.currentDetent.identifier == SheetDetent.Hidden.identifier) {
            card = null
        }
    }

    ModalBottomSheet(state = sheetState, onDismiss = onClose) {
        Scrim(enter = fadeIn(), exit = fadeOut())
        Sheet(
            modifier =
                Modifier.shadow(4.dp, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                    .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                    .background(Colors.card)
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .imePadding()
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Dragger()
                }
                card?.let { content(it) }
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

/**
 * There is an issue on ios with rememberSaveable call in rememberModalBottomSheetState. Navigating
 * away while bottom sheet is animating, the half-way transition animation state is saved when
 * coming back, so sheet is visible, even tho it should not. This custom remember avoids using
 * remember saveable.
 */
@Composable
fun rememberModalBottomSheetState(
    initialDetent: SheetDetent,
    detents: List<SheetDetent> = listOf(SheetDetent.Hidden, SheetDetent.FullyExpanded),
    animationSpec: AnimationSpec<Float> = tween(),
    velocityThreshold: () -> Dp = { 125.dp },
    positionalThreshold: (totalDistance: Dp) -> Dp = { 56.dp },
    confirmDetentChange: (SheetDetent) -> Boolean = { true },
    decayAnimationSpec: DecayAnimationSpec<Float> = rememberSplineBasedDecay(),
): ModalBottomSheetState {
    val sheetState =
        rememberBottomSheetState(
            initialDetent = initialDetent,
            detents = detents,
            animationSpec = animationSpec,
            velocityThreshold = velocityThreshold,
            positionalThreshold = positionalThreshold,
            decayAnimationSpec = decayAnimationSpec,
            confirmDetentChange = confirmDetentChange,
        )
    return remember {
        @Suppress("INVISIBLE_REFERENCE")
        ModalBottomSheetState(bottomSheetDetent = initialDetent, bottomSheetState = sheetState)
    }
}
