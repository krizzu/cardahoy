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
package com.kborowy.cardahoy.features.add_card.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import cardahoy.composeapp.generated.resources.Res
import cardahoy.composeapp.generated.resources.camera_permission_required
import cardahoy.composeapp.generated.resources.continue_
import com.kborowy.cardahoy.theme.Spacing
import com.kborowy.cardahoy.theme.l
import com.kborowy.cardahoy.theme.xxl
import com.kborowy.cardahoy.ui.buttons.ButtonPrimary
import com.kborowy.cardahoy.ui.typography.Body
import org.jetbrains.compose.resources.stringResource

@Composable
fun CameraPermissions(permission: CameraPermissions, modifier: Modifier = Modifier) {

    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = Spacing.xxl),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.weight(1f))
        Body(text = stringResource(Res.string.camera_permission_required), align = TextAlign.Center)
        Spacer(modifier = Modifier.height(Spacing.l))
        ButtonPrimary(
            onClick = permission::request,
            text = stringResource(Res.string.continue_),
        )
        Spacer(Modifier.weight(1f))
    }
}
