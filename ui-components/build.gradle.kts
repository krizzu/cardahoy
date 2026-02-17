import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeHotReload)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.androidLibrary)
}

compose.resources {
    publicResClass = true
    generateResClass = always
}

kotlin {
    jvm("desktop")

    listOf(iosX64(), iosArm64(), iosSimulatorArm64()).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "CardahoyUi"
            isStatic = true
        }
    }

    // this is required, to generate android specific resource handling (for fonts)
    // https://slack-chats.kotlinlang.org/t/26784473/hi-i-am-getting-this-runtime-error-java-lang-noclassdeffound
    androidTarget { compilerOptions { jvmTarget.set(JvmTarget.JVM_11) } }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.bundles.composeMultiplatform)
            implementation(libs.ui.composables.core)
            implementation(libs.icons.lucide)
        }
    }
}

android {
    namespace = "com.kborowy.cardahoy.ui"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
