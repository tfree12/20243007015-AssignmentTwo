plugins {
    id("com.android.application") version "9.4.1"
}

android {
    namespace = "com.tfree12.whack"
    compileSdk { version = release(37) }
    defaultConfig {
        applicationId = "com.tfree12.whack"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.9.0")
    implementation("com.google.android.material:material:1.10.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}
