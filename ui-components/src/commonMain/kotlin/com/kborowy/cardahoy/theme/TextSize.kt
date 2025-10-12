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

import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

enum class TextSize(val size: TextUnit, val lineHeight: TextUnit) {
    HeaderLarge(size = 36.sp, lineHeight = 44.sp),
    Header(size = 28.sp, lineHeight = 36.sp),
    HeaderSmall(size = 22.sp, lineHeight = 28.sp),
    Large(size = 18.sp, lineHeight = 24.sp),
    Regular(size = 16.sp, lineHeight = 24.sp),
    Small(size = 14.sp, lineHeight = 20.sp),
    XSmall(size = 12.sp, lineHeight = 16.sp),
}
