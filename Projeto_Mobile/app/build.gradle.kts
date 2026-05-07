plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.projeto_mobile"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.projeto_mobile"
        minSdk = 26
        targetSdk = 36 // Certifique-se de que o target também seja um número
        // ... restante do código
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
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}