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

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.cancel
import cardahoy.composeapp.generated.resources.confirm
import com.composables.core.Dialog
import com.composables.core.DialogPanel
import com.composables.core.Scrim
import com.composables.core.rememberDialogState
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.buttons.ButtonGhost
import com.kborowy.cardahoy.ui.card.Card
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.resources.stringResource

@Composable
fun ConfirmationDialog(
    visible: Boolean,
    title: String,
    description: String,
    onConfirm: () -> Unit,
    onClose: () -> Unit,
    destructive: Boolean = true,
) {

    val state = rememberDialogState(initiallyVisible = visible)

    LaunchedEffect(visible) { state.visible = visible }

    Dialog(state = state, onDismiss = onClose) {
        Scrim(
            enter = fadeIn(animationSpec = tween(400)),
            exit = fadeOut(animationSpec = tween(400, 200)),
        )
        DialogPanel(
            modifier = Modifier.padding(horizontal = Spacing.l),
            enter = fadeIn(animationSpec = tween(400, 20)),
            exit = fadeOut(animationSpec = tween(400)),
        ) {
            Card(
                padding = PaddingValues(horizontal = Spacing.l, vertical = Spacing.m),
                footer = {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Spacer(modifier = Modifier.weight(1f))
                        ButtonGhost(
                            text = stringResource(Res.string.cancel),
                            onClick = onClose,
                            borderWidth = 0.dp,
                            color = Colors.foreground,
                            backgroundColor = Colors.card,
                        )
                        Spacer(modifier = Modifier.width(Spacing.m))
                        ButtonGhost(
                            text = stringResource(Res.string.confirm),
                            onClick = onConfirm,
                            borderWidth = 0.dp,
                            color = if (destructive) Colors.destructive else Colors.accent,
                            backgroundColor = Colors.card,
                        )
                    }
                },
            ) {
                Column(modifier = Modifier.padding(vertical = Spacing.l)) {
                    Body(title, bold = true)
                    Spacer(modifier = Modifier.height(Spacing.l))
                    Body(description)
                    Spacer(modifier = Modifier.height(Spacing.l))
                }
            }
        }
    }
}
