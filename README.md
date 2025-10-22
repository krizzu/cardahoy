<h1 align="center">💳 Cardahoy</h1>

<p align="center">
  <b>Compose Multiplatform app for managing loyalty and membership cards.</b><br>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Compose-Multiplatform-4285F4?logo=jetpackcompose&logoColor=white" alt="Compose Multiplatform" />
  <img src="https://img.shields.io/badge/Kotlin-2.1.21-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/License-Apache_2.0-blue.svg" alt="License: Apache 2.0" />
</p>

<p align="center">
  <span><a href="https://play.google.com/store/apps/details?id=com.kborowy.cardahoy&utm_source=github"><img src="./assets/google-play.png" height="60" alt="Get it on Google Play" /></a></span>
  &nbsp;
  <span><a href="https://apps.apple.com/app/apple-store/id6749782043?pt=128052262&ct=github&mt=8"><img src="./assets/app-store.png" height="60" alt="Download on the App Store" /></a></span>
</p>


## Features

- **Add Cards:** Scan barcodes with your camera or import from files.
- **Organization:** Group cards into custom collections for easy access.
- **Card Display:** Tap to reveal barcode with **Full Brightness Mode** for quick scanning.
- **Customization:** Personalize cards with color themes and icons.
- **Offline Mode:** All cards stored locally — no network required.



## Libraries

- [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html)
- [Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform)
- [Coroutines](https://github.com/Kotlin/kotlinx.coroutines)
- [Koin](https://insert-koin.io/) - Dependency injection
- [Room](https://developer.android.com/kotlin/multiplatform/room) - Local database persistence layer
- [Datastore](https://developer.android.com/kotlin/multiplatform/datastore) - Data storage for small key-value data
- [Navigation Compose](https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-navigation-routing.html) -
  Navigation for Compose apps
- [Kotlinx Serialization](https://github.com/Kotlin/kotlinx.serialization)
- [Kermit](https://github.com/touchlab/Kermit) - Multiplatform logger + crashlytics integration
- [Accompanist Permissions](https://google.github.io/accompanist/permissions/) - Compose permissions for android
- [Kolor Picker](https://github.com/kborowy/kolor-picker) - Compose color picker component
- [Calf File Picker](https://github.com/MohamedRejeb/Calf) — File picker for Compose Multiplatform
- [Lucide Icons for Compose](https://github.com/ComposablesTeam/icons-lucide)
- [CameraX Compose](https://developer.android.com/training/camerax) - Camera library for compose android
- [Qrose](https://github.com/alexzhirkevich/qrose) - QR and 1D barcode generation library
- [Firebase Crashlytics](https://firebase.google.com/docs/crashlytics)



## Development

#### Bumping version

Update version and build number in `app_version.json`

#### Firebase

Crashlytics are enabled for both platforms.
On Android, place `google-services.json` in `composeApp/src` directory.
On iOS, place `GoogleService-Info.plist` file in `iosApp/cardahoy/`.

#### Env variables

Create `.env` file in root and add content:

```dotenv
KEYSTORE_PASSWORD=something
KEYSTORE_ALIAS=something
KEYSTORE_KEY_PASSWORD=something
DEVELOPMENT_TEAM=something
CODE_SIGNING_IDENTITY=something
PROVISIONING_PROFILE_SPECIFIER=something
```

#### Building artifacts

**Android**

```bash
fastlane android build_release
```

**iOS**

```bash
fastlane ios build_release
```



## License

```
Copyright 2025 Krzysztof Borowy

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```