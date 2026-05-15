plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.truthso.ip360.activity"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.truthso.ip360.activity"
        minSdk = 21
        targetSdk = 30
        versionCode = 102
        versionName = "3.2.2"
    }

    signingConfigs {
        create("release") {
            storeFile = file("release-key.jks")
            storePassword = "android123"
            keyAlias = "release"
            keyPassword = "android123"
            enableV1Signing = true
            enableV2Signing = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.getByName("release")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    packaging {
        resources {
            excludes += setOf(
                "META-INF/*.version",
                "META-INF/services/**",
                "META-INF/com/android/build/gradle/**"
            )
        }
    }

    lint {
        checkReleaseBuilds = false
        abortOnError = false
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.startup:startup-runtime:1.1.1")
    implementation("androidx.emoji2:emoji2:1.4.0")
    implementation("androidx.lifecycle:lifecycle-process:2.6.2")
}
