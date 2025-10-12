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

enum class Spacing(val value: Dp) {
    XS(4.dp),
    S(8.dp),
    M(12.dp),
    L(18.dp),
    XL(24.dp),
    XXL(36.dp);

    companion object
}

/** 4 dp */
val Spacing.Companion.xs: Dp
    get() = Spacing.XS.value

/** 8 dp */
val Spacing.Companion.s: Dp
    get() = Spacing.S.value

/** 12 dp */
val Spacing.Companion.m: Dp
    get() = Spacing.M.value

/** 18 dp */
val Spacing.Companion.l: Dp
    get() = Spacing.L.value

/** 24 dp */
val Spacing.Companion.xl: Dp
    get() = Spacing.XL.value

/** 36 dp */
val Spacing.Companion.xxl: Dp
    get() = Spacing.XXL.value
