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
package com.kborowy.cardahoy.theme

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class Radius(val value: Dp) {

    S(4.dp),
    M(8.dp),
    L(16.dp);

    companion object
}

val Radius.Companion.s: Dp
    get() = Radius.S.value

val Radius.Companion.m: Dp
    get() = Radius.M.value

val Radius.Companion.l: Dp
    get() = Radius.L.value
