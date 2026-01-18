plugins {
    alias(libs.plugins.notes.android.library)
    alias(libs.plugins.notes.android.hilt)
    alias(libs.plugins.notes.android.room)
}

android {
    namespace = "com.biometriaaplicada.core.database"
}

dependencies {
    api(projects.core.model)
    api(projects.core.common)
}