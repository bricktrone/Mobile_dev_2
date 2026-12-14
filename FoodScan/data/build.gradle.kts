plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "ru.mirea.khrechko.foodscan.data"
    compileSdk = 36

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(project(":domain"))

    // Remote product catalog (Open Food Facts).
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // Local favorites database.
    implementation("androidx.room:room-runtime:2.8.5")
    annotationProcessor("androidx.room:room-compiler:2.8.5")

    // Firebase authentication.
    implementation(libs.firebase.auth)

    // On-device image recognition.
    implementation("org.tensorflow:tensorflow-lite-task-vision:0.4.4")
}
