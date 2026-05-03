// ─────────────────────────────────────────────
//  build.gradle (app-level)
//  ─────────────────────
//  This file defines:
//  1. App version, SDK targets
//  2. All dependencies (libraries we use)
//  3. Kotlin/Compose compiler settings
//
//  KEY LIBRARIES:
//  • Jetpack Compose  → Modern UI toolkit
//  • Material 3       → Google design system
//  • Navigation Compose → Screen navigation
//  • ViewModel        → MVVM architecture
//  • Kotlin Coroutines → Async (for AI delay)
// ─────────────────────────────────────────────

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace  = "com.electraguide"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.electraguide"
        minSdk        = 24          // Android 7.0+ (covers 95%+ of devices)
        targetSdk     = 35
        versionCode   = 1
        versionName   = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // Java/Kotlin version compatibility
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }

    // Enable Jetpack Compose
    buildFeatures {
        compose = true
    }
}

dependencies {

    // ── Jetpack Compose BOM ───────────────────
    // BOM = Bill of Materials: ensures all Compose
    // libraries use compatible versions automatically
    val composeBom = platform(libs.androidx.compose.bom)
    implementation(composeBom)
    androidTestImplementation(composeBom)

    // ── Core Compose ──────────────────────────
    implementation(libs.androidx.ui)                     // Core UI engine
    implementation(libs.androidx.ui.graphics)            // Graphics primitives
    implementation(libs.androidx.ui.tooling.preview)     // Preview in Android Studio

    // ── Material Design 3 ─────────────────────
    implementation(libs.androidx.material3)              // M3 components (Button, Card, etc.)
    implementation(libs.material)                        // XML Material components (required for themes.xml)

    // ── Material Icons Extended ───────────────
    // Contains 1000+ icons (Home, Chat, ArrowBack, etc.)
    implementation("androidx.compose.material:material-icons-extended")

    // ── Navigation ────────────────────────────
    // Handles screen transitions, backstack, routes
    implementation("androidx.navigation:navigation-compose:2.8.5")

    // ── ViewModel + Lifecycle ─────────────────
    // ViewModel survives screen rotations
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // ── Activity Compose ──────────────────────
    // Required for setContent {} in MainActivity
    implementation(libs.androidx.activity.compose)

    // ── Kotlin Coroutines ─────────────────────
    // Used in ViewModel for delay() and async chat response
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")

    // ── Core KTX ─────────────────────────────
    implementation(libs.androidx.core.ktx)

    // ── Testing ───────────────────────────────
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}
