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

import androidx.compose.runtime.*
import com.kborowy.cardahoy.core.log.rememberLogger
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSNotificationCenter
import platform.Foundation.NSOperationQueue
import platform.UIKit.UIScreen
import platform.UIKit.UIScreenBrightnessDidChangeNotification

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun rememberBrightScreen(enabled: Boolean) {
    val log = rememberLogger("rememberBrightScreenIos")
    var lastKnowBrightness by remember { mutableStateOf(UIScreen.mainScreen.brightness) }

    DisposableEffect(Unit) {
        fun onChange(notification: platform.Foundation.NSNotification?) {
            log.i("Brightness is now: ${UIScreen.mainScreen.brightness}")
            lastKnowBrightness = UIScreen.mainScreen.brightness
        }

        val observer =
            NSNotificationCenter.defaultCenter.addObserverForName(
                name = UIScreenBrightnessDidChangeNotification,
                `object` = null,
                queue = NSOperationQueue.mainQueue,
                usingBlock = ::onChange,
            )

        onDispose {
            UIScreen.mainScreen.brightness = lastKnowBrightness
            NSNotificationCenter.defaultCenter.removeObserver(observer)
        }
    }

    LaunchedEffect(enabled) {
        UIScreen.mainScreen.brightness = if (enabled) 1.0 else lastKnowBrightness
    }
}
