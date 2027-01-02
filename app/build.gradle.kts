import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "io.kyrenaios.shixian.icons"
    compileSdk = 36
    defaultConfig {
        applicationId = "io.kyrenaios.shixian.icons"
        minSdk = 31
        targetSdk = 35
        versionCode = 4
        versionName = "1.0.1"
    }
    // The release key and its password stay outside the project. Without them, release builds come out unsigned.
    val signing = rootProject.file("../Android/signing/shixian.properties")
    if (signing.exists()) signingConfigs.create("release") {
        val p = Properties().apply { signing.inputStream().use { load(it) } }
        storeFile = file(p.getProperty("storeFile")); storePassword = p.getProperty("storePassword")
        keyAlias = p.getProperty("keyAlias"); keyPassword = p.getProperty("keyPassword")
    }
    buildTypes {
        release {
            // Launchers look the icons up by name, so nothing may be shrunk or renamed
            isMinifyEnabled = false
            signingConfig = signingConfigs.findByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
