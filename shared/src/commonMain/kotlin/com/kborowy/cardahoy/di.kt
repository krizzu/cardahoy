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
package com.kborowy.cardahoy

import com.kborowy.cardahoy.data.database.CardAhoyDatabase
import com.kborowy.cardahoy.data.database.create
import com.kborowy.cardahoy.data.repository.CardsRepository
import com.kborowy.cardahoy.data.repository.CollectionsRepository
import com.kborowy.cardahoy.data.repository.DefaultCardsRepository
import com.kborowy.cardahoy.data.repository.DefaultCollectionsRepository
import org.koin.core.module.Module
import org.koin.dsl.module

internal expect fun sharedPlatformModule(): Module

val sharedModule = module {
    includes(sharedPlatformModule())

    single<CardAhoyDatabase> { CardAhoyDatabase.create(builder = get()) }

    single<CardsRepository> { DefaultCardsRepository(db = get()) }

    single<CollectionsRepository> { DefaultCollectionsRepository(db = get()) }
}
