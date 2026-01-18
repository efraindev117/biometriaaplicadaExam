plugins {
    alias(libs.plugins.notes.android.library.compose)
    alias(libs.plugins.notes.android.library)
}

android {
    namespace = "com.biometriaaplicada.core.ui"
}

dependencies {
    api(projects.core.desingsystem)
    api(projects.core.model)
    api(projects.core.common)
}