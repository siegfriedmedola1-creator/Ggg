plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "cm.megavpn"
    compileSdk = 36

    defaultConfig {
        applicationId = "cm.megavpn"
        minSdk = 23
        targetSdk = 35
        versionCode = 2
        versionName = "0.2.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // Official embeddable WireGuard tunnel engine for Android.
    implementation("com.wireguard.android:tunnel:1.0.20260102")

    // Required by the WireGuard Android library for Java 8+ APIs on supported devices.
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.3")
}
