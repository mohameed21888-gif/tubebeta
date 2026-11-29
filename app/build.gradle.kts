plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

// Release signing is read from environment variables (set by GitHub Actions from repo secrets).
// When they are absent (pull requests, local builds) the release build is simply left unsigned.
val keystorePath: String? = System.getenv("TUBEBETA_KEYSTORE_PATH")

android {
    namespace = "com.mohameedhassan.tubebeta"
        compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "com.mohameedhassan.tubebeta"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0-beta"
    }

    if (keystorePath != null) {
        signingConfigs {
            create("release") {
                storeFile = file(keystorePath)
                storePassword = System.getenv("TUBEBETA_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("TUBEBETA_KEY_ALIAS")
                keyPassword = System.getenv("TUBEBETA_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            if (keystorePath != null) {
                signingConfig = signingConfigs.getByName("release")
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.ktx)
}
