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

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.*
import com.kborowy.cardahoy.domain.model.IconName
import com.kborowy.cardahoy.theme.Colors

@Composable
fun IconImage(
    icon: IconName,
    color: Color = Colors.foreground,
    size: Dp = 40.dp,
    modifier: Modifier = Modifier,
) {
    IconImage(iconVector = icon.toVector(), size = size, color = color, modifier = modifier)
}

@Composable
fun IconImage(
    iconVector: ImageVector,
    color: Color = Colors.foreground,
    size: Dp = 40.dp,
    modifier: Modifier = Modifier,
) {
    Image(
        imageVector = iconVector,
        colorFilter = ColorFilter.tint(color),
        contentDescription = null,
        modifier = modifier.size(size),
    )
}

private fun IconName.toVector(): ImageVector {
    return when (this) {
        // Shopping & Retail
        IconName.SHOPPING_BAG -> Lucide.ShoppingBag
        IconName.STORE -> Lucide.Store
        IconName.SHIRT -> Lucide.Shirt
        IconName.BOOK -> Lucide.Book
        IconName.CAMERA -> Lucide.Camera
        IconName.MONITOR -> Lucide.Monitor
        IconName.GEM -> Lucide.Gem
        IconName.FLOWER -> Lucide.Flower
        IconName.PALETTE -> Lucide.Palette
        IconName.TOY_BRICK -> Lucide.ToyBrick
        IconName.HOUSE -> Lucide.House

        // Food & Drink
        IconName.UTENSILS -> Lucide.Utensils
        IconName.COFFEE -> Lucide.Coffee
        IconName.PIZZA -> Lucide.Pizza
        IconName.MILK -> Lucide.Milk
        IconName.APPLE -> Lucide.Apple
        IconName.COOKIE -> Lucide.Cookie
        IconName.BEER -> Lucide.Beer

        // Health & Wellness
        IconName.HEART -> Lucide.Heart
        IconName.DUMBBELL -> Lucide.Dumbbell
        IconName.SYRINGE -> Lucide.Syringe
        IconName.STETHOSCOPE -> Lucide.Stethoscope
        IconName.BIKE -> Lucide.Bike

        // Travel & Transportation
        IconName.PLANE -> Lucide.Plane
        IconName.CAR -> Lucide.Car
        IconName.BUS -> Lucide.Bus
        IconName.TRAIN -> Lucide.TrainFront
        IconName.HOTEL -> Lucide.Hotel
        IconName.MAP_PIN -> Lucide.MapPin

        // Services & Utilities
        IconName.BRIEFCASE -> Lucide.Briefcase
        IconName.PHONE -> Lucide.Phone
        IconName.WIFI -> Lucide.Wifi
        IconName.LIGHTBULB -> Lucide.Lightbulb
        IconName.WRENCH -> Lucide.Wrench
        IconName.SCISSORS -> Lucide.Scissors
        IconName.BRUSH -> Lucide.Brush
        IconName.BANKNOTE -> Lucide.Banknote

        // Entertainment & Hobbies
        IconName.FILM -> Lucide.Film
        IconName.GAMEPAD -> Lucide.Gamepad
        IconName.MUSIC -> Lucide.Music
        IconName.TICKET -> Lucide.Ticket
        IconName.GALLERY_HORIZONTAL -> Lucide.GalleryHorizontal
        IconName.POPCORN -> Lucide.Popcorn
        IconName.GLOBE -> Lucide.Globe
        IconName.PUZZLE -> Lucide.Puzzle
    }
}
