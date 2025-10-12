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
package com.kborowy.cardahoy.di

import co.touchlab.kermit.Logger
import com.kborowy.cardahoy.core.log.Logz
import com.kborowy.cardahoy.features.cards.CardsViewModel
import com.kborowy.cardahoy.features.collections.CollectionsViewModel
import com.kborowy.cardahoy.features.modify_collection.CollectionViewModel
import com.kborowy.cardahoy.sharedModule
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.core.parameter.parametersOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

private val appModule = module {
    factory<Logger> { params -> Logz(params[0]) }

    viewModel {
        CardsViewModel(
            cardsRepo = get(),
            collectionsRepo = get(),
            log = get { parametersOf("CardsViewModel") },
        )
    }
    viewModelOf(::CollectionsViewModel)
    viewModel { params ->
        CollectionViewModel(
            collectionId = params.getOrNull(),
            collectionsRepo = get(),
            cardRepo = get(),
            log = get { parametersOf("CollectionViewModel") },
        )
    }
}

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        modules(appModule, sharedModule)
        config?.invoke(this)
    }
}
