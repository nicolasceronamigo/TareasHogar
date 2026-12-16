plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.google.services)
}

android {

    namespace = "com.example.tareashogar"

    compileSdk {
        version = release(36)
    }

    // HABILITAR GENERACION DE BUILDCONFIG
    buildFeatures {
        buildConfig = true
    }

    defaultConfig {

        applicationId = "com.example.tareashogar"

        minSdk = 24
        targetSdk = 36

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {

        release {

            isMinifyEnabled = false

            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {

        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    // ANDROID
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // FIREBASE BOM
    implementation(platform(libs.firebase.bom))

    // FIREBASE AUTHENTICATION
    implementation(libs.firebase.auth)

    // FIRESTORE
    implementation(libs.firebase.firestore)

    // FIREBASE AI LOGIC - GEMINI
    implementation(libs.firebase.ai)

    // FIREBASE APP CHECK - DEBUG
    implementation(libs.firebase.appcheck.debug)

    // TESTING
    testImplementation(libs.junit)

    androidTestImplementation(libs.androidx.junit)

    androidTestImplementation(libs.androidx.espresso.core)
}
