import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.ksp)
    alias(libs.plugins.serialization)
    alias(libs.plugins.google.services)
    alias(libs.plugins.google.crashlytics)
}

ksp {
    arg("KOIN_USE_COMPOSE_VIEWMODEL", "true")
    arg("KOIN_CONFIG_CHECK", "true")
}

kotlin {
    androidTarget { compilerOptions { jvmTarget.set(JvmTarget.JVM_11) } }

    listOf(iosX64(), iosArm64(), iosSimulatorArm64()).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
            binaryOption("bundleId", "com.kborowy.cardahoy")
        }
    }

    jvm("desktop")

    sourceSets {
        all {
            // allow to call detachObjCObject in CameraView in iOS
            languageSettings.optIn("kotlin.native.internal.InternalForKotlinNative")
        }

        val desktopMain by getting

        commonMain.dependencies {
            implementation(projects.shared)
            implementation(projects.uiComponents)
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodel.compose)
            implementation(libs.androidx.lifecycle.runtime.compose)
            implementation(project.dependencies.platform(libs.koin.bom))
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.vm)
            implementation(libs.navigation.compose)
            implementation(libs.serialization.json)
            implementation(libs.compose.colorpicker)
            implementation(libs.icons.lucide)
            implementation(libs.ui.composables.core)
            implementation(libs.qrose.core)
            implementation(libs.qrose.oned)
            implementation(libs.calf.filePicker)
            implementation(libs.logger.kermit)
            implementation(libs.logger.crashkios)
            implementation(libs.logger.crashlytics)
            implementation(libs.coroutines.core)
            implementation(libs.bundles.datastore)
        }

        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
            implementation(libs.koin.android)
            implementation(libs.androidx.camera.core)
            implementation(libs.androidx.camera.compose)
            implementation(libs.androidx.camera.lifecycle)
            implementation(libs.androidx.camera.camera2)
            implementation(libs.accompanist.permissions)
            implementation(libs.google.mlkit.barcodescanning)
            implementation(libs.coroutines.android)
            implementation(libs.coroutines.playServices)
            implementation(libs.android.gms.playServicesTasks.get().toString()) {
                // https://github.com/Kotlin/kotlinx.coroutines/blob/master/integration/kotlinx-coroutines-play-services/build.gradle.kts#L1
                exclude(group = "com.android.support")
            }
            implementation(project.dependencies.platform(libs.firebase.bom))
            implementation(libs.firebase.crashlytics)
            implementation(libs.androidx.splashscreen)
        }

        desktopMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.coroutines.swing)
        }
    }
    // opt-in to use Uuid
    compilerOptions { freeCompilerArgs.add("-opt-in=kotlin.uuid.ExperimentalUuidApi") }
}

android {
    namespace = "com.kborowy.cardahoy"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.kborowy.cardahoy"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = project.properties["APP_BUILD_NUMBER"]?.toString()?.toInt() ?: 1
        versionName = project.properties["APP_VERSION"]?.toString() ?: "0.0.1-dev"
    }

    buildFeatures {
        buildConfig = true
    }

    packaging { resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" } }

    signingConfigs {
        create("release") {
            storeFile = project.file("cardahoy.jks")
            storePassword = project.properties["KEYSTORE_PASSWORD"].toString()
            keyAlias = project.properties["KEYSTORE_ALIAS"].toString()
            keyPassword = project.properties["KEYSTORE_KEY_PASSWORD"].toString()
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                // Default file with automatically generated optimization rules.
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies { debugImplementation(compose.uiTooling) }

compose.desktop {
    application {
        mainClass = "com.kborowy.cardahoy.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "com.kborowy.cardahoy"
            packageVersion = "1.0.0"
        }
    }
}
