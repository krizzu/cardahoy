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

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.savedstate.SavedState
import androidx.savedstate.read
import androidx.savedstate.write
import com.kborowy.cardahoy.data.repository.CardsRepository
import com.kborowy.cardahoy.domain.model.Barcode
import com.kborowy.cardahoy.features.add_card.AddCardScreen
import com.kborowy.cardahoy.features.add_card.navigation.AddCardRoute
import com.kborowy.cardahoy.features.cards.CardsScreen
import com.kborowy.cardahoy.features.cards.navigation.CardsRoute
import com.kborowy.cardahoy.features.collections.CollectionsScreen
import com.kborowy.cardahoy.features.collections.navigation.CollectionsRoute
import com.kborowy.cardahoy.features.modify_card.CreateCardScreen
import com.kborowy.cardahoy.features.modify_card.ModifyCardScreen
import com.kborowy.cardahoy.features.modify_card.navigation.CreateCardRoute
import com.kborowy.cardahoy.features.modify_card.navigation.ModifyCardRoute
import com.kborowy.cardahoy.features.modify_collection.CreateCollectionScreen
import com.kborowy.cardahoy.features.modify_collection.ModifyCollectionScreen
import com.kborowy.cardahoy.features.modify_collection.navigation.CreateCollectionRoute
import com.kborowy.cardahoy.features.modify_collection.navigation.ModifyCollectionRoute
import com.kborowy.cardahoy.theme.CardahoyThemeProvider
import com.kborowy.cardahoy.utils.encodeUrl
import kotlin.reflect.typeOf
import kotlin.uuid.Uuid
import kotlinx.serialization.json.Json
import org.koin.compose.KoinContext
import org.koin.compose.koinInject

@Composable
fun App() {
    val navController = rememberNavController()
    MaterialTheme {
        CardahoyThemeProvider {
            KoinContext {
                NavHost(navController = navController, startDestination = CardsRoute) {
                    composable<CardsRoute>(typeMap = mapOf(typeOf<Uuid?>() to UuidNavType)) {
                        CardsScreen(
                            navigateAddCard = { navController.navigate(AddCardRoute) },
                            navigateToCollections = { navController.navigate(CollectionsRoute) },
                            navigateToModifyCard = { cardId ->
                                navController.navigate(ModifyCardRoute(cardId))
                            },
                        )
                    }

                    composable<AddCardRoute> {
                        AddCardScreen(
                            navigateToModify = { barcode ->
                                navController.popBackStack()
                                navController.navigate(CreateCardRoute(barcode))
                            },
                            navigateBack = { navController.popBackStack() },
                        )
                    }

                    composable<CreateCardRoute>(
                        typeMap = mapOf(typeOf<Barcode>() to BarcodeNavType)
                    ) { backstack ->
                        val route: CreateCardRoute = backstack.toRoute()
                        val repo = koinInject<CardsRepository>()
                        CreateCardScreen(
                            barcode = route.barcode,
                            repo = repo,
                            navigateToCards = {
                                navController.popBackStack(route = CardsRoute, inclusive = false)
                            },
                        )
                    }

                    composable<ModifyCardRoute>(typeMap = mapOf(typeOf<Uuid>() to UuidNavType)) {
                        backStackEntry ->
                        val route: ModifyCardRoute = backStackEntry.toRoute()
                        val repo = koinInject<CardsRepository>()
                        ModifyCardScreen(
                            cardId = route.cardId,
                            repo = repo,
                            navigateToCards = {
                                navController.popBackStack(route = CardsRoute, inclusive = false)
                            },
                        )
                    }

                    composable<CollectionsRoute> {
                        CollectionsScreen(
                            navigateBack = navController::popBackStack,
                            navigateToCreateCollection = {
                                navController.navigate(CreateCollectionRoute)
                            },
                            navigateToCollection = { id ->
                                navController.navigate(ModifyCollectionRoute(id))
                            },
                        )
                    }

                    composable<ModifyCollectionRoute>(
                        typeMap = mapOf(typeOf<Uuid>() to UuidNavType)
                    ) { backstack ->
                        val route: ModifyCollectionRoute = backstack.toRoute()
                        ModifyCollectionScreen(
                            collectionId = route.collectionId,
                            navigateToCollectionList = {
                                navController.popBackStack(
                                    route = CollectionsRoute,
                                    inclusive = false,
                                )
                            },
                        )
                    }

                    composable<CreateCollectionRoute> { backstack ->
                        CreateCollectionScreen(
                            navigateToCollectionList = {
                                navController.popBackStack(
                                    route = CollectionsRoute,
                                    inclusive = false,
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

private object UuidNavType : NavType<Uuid?>(isNullableAllowed = true) {
    override fun get(bundle: SavedState, key: String): Uuid? {
        val str = bundle.read { this.getString(key) }
        return Uuid.parse(str)
    }

    override fun parseValue(value: String): Uuid {
        return Uuid.parse(value)
    }

    override fun put(bundle: SavedState, key: String, value: Uuid?) {
        bundle.write { putString(key, value.toString()) }
    }
}

private object BarcodeNavType : NavType<Barcode>(isNullableAllowed = false) {
    private val json = Json { ignoreUnknownKeys = false }

    override fun parseValue(value: String): Barcode {
        val decoded = json.decodeFromString<Barcode>(value)
        return decoded
    }

    // need to url encode this one, because it contains url
    override fun serializeAsValue(value: Barcode): String {
        val serialized = encodeUrl(json.encodeToString(value))
        return serialized
    }

    override fun get(bundle: SavedState, key: String): Barcode? {
        val jsonString = bundle.read { getString(key) }
        return json.decodeFromString<Barcode>(jsonString)
    }

    override fun put(bundle: SavedState, key: String, value: Barcode) {
        val encoded = json.encodeToString(value)
        bundle.write { putString(key, encoded) }
    }
}
