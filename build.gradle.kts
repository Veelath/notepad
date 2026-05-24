plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.jetbrainsKotlinAndroid) apply false
    id("com.google.gms.google-services") version "4.4.4" apply false
}

// ← ADD THIS BELOW
subprojects {
    configurations.all {
        resolutionStrategy {
            force("androidx.core:core-ktx:1.9.0")
            force("androidx.core:core:1.9.0")
        }
    }
}