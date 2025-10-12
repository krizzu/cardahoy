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

@Immutable @Serializable data class Icon(val name: IconName, val colorArgb: Int)

enum class IconName {
    // Shopping & Retail
    SHOPPING_BAG,
    STORE,
    SHIRT,
    BOOK,
    CAMERA,
    MONITOR,
    GEM,
    FLOWER,
    PALETTE,
    TOY_BRICK,
    HOUSE,

    // Food & Drink
    UTENSILS,
    COFFEE,
    PIZZA,
    MILK,
    APPLE,
    COOKIE,
    BEER,

    // Health & Wellness
    HEART,
    DUMBBELL,
    SYRINGE,
    STETHOSCOPE,
    BIKE,

    // Travel & Transportation
    PLANE,
    CAR,
    BUS,
    TRAIN,
    HOTEL,
    MAP_PIN,

    // Services & Utilities
    BRIEFCASE,
    PHONE,
    WIFI,
    LIGHTBULB,
    WRENCH,
    SCISSORS,
    BRUSH,
    BANKNOTE,

    // Entertainment & Hobbies
    FILM,
    GAMEPAD,
    MUSIC,
    TICKET,
    GALLERY_HORIZONTAL,
    POPCORN,
    GLOBE,
    PUZZLE,
}
