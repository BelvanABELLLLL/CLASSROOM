plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)  // ADD THIS LINE
}

android {
    namespace = "com.example.teacher"
    compileSdk = 36  // Awalnya 34

    defaultConfig {
        applicationId = "com.example.teacher"
        minSdk = 27  // API 27 OREO
        targetSdk = 36 // Awalnya 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        viewBinding = true  // ENABLE VIEW BINDING
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // NEW: Add RecyclerView and CardView using version catalog
    implementation(libs.recyclerview)
    implementation(libs.cardview)

    // TAMBAHKAN dependency ini untuk menghindari error
    implementation("androidx.core:core-ktx:1.12.0")  // versi yang lebih rendah

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}