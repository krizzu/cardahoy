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

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class ColorScheme(
    val primary: Color,
    val primaryForeground: Color,
    val secondary: Color,
    val secondaryForeground: Color,
    val accent: Color,
    val accentForeground: Color,
    val card: Color,
    val cardForeground: Color,
    val background: Color,
    val foreground: Color,
    val destructive: Color,
    val muted: Color,
    val border: Color,
    val input: Color,
)

/** Based on Sunset Horizon theme from https://shadcnstudio.com/theme-editor */
val LightColorScheme =
    ColorScheme(
        primary = Color.fromHex("#ff8163"),
        primaryForeground = Color.fromHex("#ffffff"),
        secondary = Color.fromHex("#ffedea"),
        secondaryForeground = Color.fromHex("#b45340"),
        accent = Color.fromHex("#fdb57e"),
        accentForeground = Color.fromHex("#3d3637"),
        background = Color.fromHex("#fffbf5"),
        foreground = Color.fromHex("#3d3637"),
        destructive = Color.fromHex("#e63745"),
        muted = Color.fromHex("#fff1ea"),
        border = Color.fromHex("#ffe0d5"),
        input = Color.fromHex("#ffe0d5"),
        card = Color.fromHex("#ffffff"),
        cardForeground = Color.fromHex("#3d3637"),
    )

val DarkColorScheme =
    ColorScheme(
        primary = Color.fromHex("#ff8163"),
        primaryForeground = Color.fromHex("#ffffff"),
        secondary = Color.fromHex("#453940"),
        secondaryForeground = Color.fromHex("#f1e9e5"),
        accent = Color.fromHex("#fdb57e"),
        accentForeground = Color.fromHex("#2c2025"),
        background = Color.fromHex("2c2025"),
        foreground = Color.fromHex("#f1e9e5"),
        destructive = Color.fromHex("#e63745"),
        muted = Color.fromHex("3a2f36"),
        border = Color.fromHex("#453940"),
        input = Color.fromHex("#453940"),
        card = Color.fromHex("#3a2f36"),
        cardForeground = Color.fromHex("#f1e9e5"),
    )

@OptIn(ExperimentalStdlibApi::class)
private fun Color.Companion.fromHex(hex: String): Color {
    require(hex.removePrefix("#").length == 6) { "hex string should have 6 digits, received: $hex" }
    val (red, green, blue) = hex.removePrefix("#").chunked(2)
    return Color(red = red.hexToInt(), green = green.hexToInt(), blue = blue.hexToInt())
}
