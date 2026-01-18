plugins {
    alias(libs.plugins.notes.android.library)
    alias(libs.plugins.notes.android.hilt)
}

android {
    namespace = "com.biometriaaplicada.notes.core.data"
}

dependencies {
    api(projects.core.database)
    api(projects.core.model)
    api(projects.core.common)
}