plugins {
    alias(libs.plugins.notes.android.library.compose)
    alias(libs.plugins.notes.android.library)
}

android {
    namespace = "com.biometriaaplicada.core.desingsystem"
}

dependencies {
    implementation(libs.material.icons)
    implementation(libs.androidx.navigation.compose)
    implementation("io.coil-kt:coil-compose:2.5.0")
}