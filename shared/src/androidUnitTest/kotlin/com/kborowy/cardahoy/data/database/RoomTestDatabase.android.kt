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
package com.kborowy.cardahoy.data.database

import androidx.room.Room
import androidx.test.platform.app.InstrumentationRegistry
import com.kborowy.cardahoy.data.repository.CardsRepository
import com.kborowy.cardahoy.data.repository.CollectionsRepository
import com.kborowy.cardahoy.data.repository.DefaultCardsRepository
import com.kborowy.cardahoy.data.repository.DefaultCollectionsRepository
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class) actual open class RobolectricTest actual constructor()

actual abstract class RoomDatabaseTest actual constructor() : RobolectricTest() {
    private lateinit var db: CardAhoyDatabase

    actual fun getCardsRepo(): CardsRepository {
        return DefaultCardsRepository(db)
    }

    actual fun getCollectionRepo(): CollectionsRepository = DefaultCollectionsRepository(db)

    actual fun prepare() {
        db =
            Room.inMemoryDatabaseBuilder(
                    InstrumentationRegistry.getInstrumentation().context,
                    CardAhoyDatabase::class.java,
                )
                .allowMainThreadQueries()
                .build()
    }

    actual fun teardown() {
        db.close()
    }
}
