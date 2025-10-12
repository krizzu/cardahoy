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
package com.kborowy.cardahoy.components.rememberBrightScreen

import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

@Composable
actual fun rememberBrightScreen(enabled: Boolean) {
    val act = LocalActivity.current

    LaunchedEffect(enabled, act) {
        if (act == null) {
            return@LaunchedEffect
        }

        act.window.attributes =
            act.window.attributes.apply { this.screenBrightness = if (enabled) 1f else -1f }
    }
}
