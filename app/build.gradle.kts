plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}


android {
    namespace = "com.workit.webui" // поменяй на свой package, если нужно
    compileSdk = 36

    defaultConfig {
        applicationId = "com.workit.webui" // поменяй при необходимости
        minSdk = 21
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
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

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.1") // Для AppCompatActivity
    implementation("com.google.android.material:material:1.13.0")
    implementation("androidx.core:core-ktx:1.12.0")

    // WebView входит в SDK, здесь все верно
}
