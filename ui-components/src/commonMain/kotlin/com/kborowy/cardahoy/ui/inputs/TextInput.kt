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
package com.kborowy.cardahoy.ui.inputs

import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.composeunstyled.TextField
import com.composeunstyled.TextInput
import com.kborowy.cardahoy.theme.*
import com.kborowy.cardahoy.ui.typography.Body

@Composable
fun TextInput(
    value: String,
    onChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "",
    placeholder: String = "",
    error: String? = null,
    textColor: Color = Colors.foreground,
    textSize: TextSize = TextSize.Regular,
    keyboardActions: KeyboardActions? = null,
    onFocus: (() -> Unit)? = null,
    onBlur: (() -> Unit)? = null,
    leftIcon: (@Composable () -> Unit)? = null,
) {
    val focus = LocalFocusManager.current
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    var touched by remember { mutableStateOf(false) }

    val hasLabel = label.isNotBlank()
    val hasError = error != null && error.isNotBlank()

    LaunchedEffect(isFocused) {
        if (isFocused && !touched) {
            touched = true
        }
    }

    LaunchedEffect(isFocused, touched) {
        if (!touched) {
            return@LaunchedEffect
        }
        if (isFocused) {
            onFocus?.invoke()
        } else {
            onBlur?.invoke()
        }
    }

    Column(modifier = modifier) {
        if (hasLabel) {
            Body(text = label, color = Colors.foreground, size = TextSize.Small, bold = true)
        }
        if (error != null && error.isNotBlank()) {
            if (hasLabel) {
                Spacer(modifier = Modifier.height(Spacing.xs))
            }
            Body(error, color = Colors.destructive, bold = true, size = TextSize.Small)
        }

        if (hasError or hasLabel) {
            Spacer(modifier = Modifier.height(Spacing.xs))
        }

        val borderColor =
            when {
                hasError -> Colors.destructive
                isFocused -> Colors.primary
                else -> Colors.border
            }

        val backgroundColor =
            when {
                hasError -> Colors.destructive.copy(alpha = 0.2f)
                isFocused -> Colors.card
                else -> Color.Unspecified
            }

        TextField(
            value = value,
            onValueChange = onChange,
            fontSize = textSize.size,
            singleLine = true,
            textColor = textColor,
            interactionSource = interactionSource,
            keyboardActions = keyboardActions ?: KeyboardActions(onDone = { focus.clearFocus() }),
        ) {
            TextInput(
                placeholder = {
                    Body(
                        if (isFocused) "" else placeholder,
                        color = textColor.copy(alpha = 0.5f),
                        size = textSize,
                    )
                },
                contentPadding = PaddingValues(horizontal = Spacing.s, vertical = Spacing.m),
                contentColor = textColor,
                backgroundColor = backgroundColor,
                shape = RoundedCornerShape(Radius.m),
                modifier =
                    Modifier.border(
                        width = 2.dp,
                        color = borderColor,
                        shape = RoundedCornerShape(Radius.m),
                    ),
                trailing = leftIcon,
            )
        }
    }
}

@Composable
fun TextInputGhost(
    value: String,
    onChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    textColor: Color = Colors.foreground,
    placeholder: String = "",
    placeholderTextColor: Color = textColor.copy(alpha = 0.7f),
    textSize: TextUnit = TextSize.Large.size,
    textAlign: TextAlign = TextAlign.Unspecified,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    val interactionSource = remember { MutableInteractionSource() }

    TextField(
        value = value,
        onValueChange = onChange,
        modifier = modifier,
        fontSize = textSize,
        singleLine = true,
        textColor = textColor,
        interactionSource = interactionSource,
        keyboardActions = keyboardActions,
        textAlign = textAlign,
    ) {
        TextInput(
            placeholder = {
                Body(placeholder, color = placeholderTextColor, size = TextSize.Large)
            },
            contentPadding = PaddingValues(horizontal = Spacing.s, vertical = Spacing.m),
            contentColor = textColor,
            backgroundColor = Color.Unspecified,
        )
    }
}
