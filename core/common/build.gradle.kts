plugins {
    alias(libs.plugins.notes.android.library)
    alias(libs.plugins.notes.android.hilt)
}

android {
    namespace = "com.biometriaaplicada.notes.core.common"
}

dependencies {
    api(projects.core.model)
    implementation(libs.kotlinx.coroutines.core)
}