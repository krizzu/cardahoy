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
package com.kborowy.cardahoy.domain.model

import androidx.compose.runtime.Immutable
import kotlinx.serialization.Serializable

@Immutable
enum class BarcodeType {
    /**
     * A high-density, alphanumeric barcode that can encode all 128 ASCII characters. Popular for
     * membership cards because it can store a lot of information in a compact space. ex. Gym
     * memberships, loyalty cards, and event tickets.
     */
    CODE_128,

    /**
     * A variable-length, alphanumeric barcode that can encode uppercase letters, numbers, and a few
     * special characters. Commonly used for membership cards, inventory tracking, and ID badges.
     * ex. Retail loyalty cards, library cards.
     */
    CODE_39,

    /**
     * A 2D barcode that can store large amounts of data, including URLs, text, and other
     * information. Increasingly popular for membership cards, especially in apps or digital
     * wallets. ex. Gym memberships, loyalty programs, and event tickets.
     */
    QR_CODE,

    /**
     * A 13-digit numeric barcode standard used globally for retail products. Less common for
     * membership cards but sometimes used in retail loyalty programs.
     */
    EAN_13,

    /**
     * A 12-digit numeric barcode standard widely used in the United States and Canada for retail
     * products. Rarely used for membership cards, but can be adapted for loyalty programs.
     */
    UPC_A,
}

@Serializable
@Immutable
data class Barcode(
    val type: BarcodeType,
    val value: String, // raw value of the barcode
    val displayValue: String = value, // user friendly value, fallback to raw value if not available
)
