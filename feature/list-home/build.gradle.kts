plugins {
    alias(libs.plugins.notes.android.feature)
    alias(libs.plugins.notes.android.library.compose)
}

android {
    namespace = "com.biometriaaplicada.feature.list_home"
}

dependencies {
    api(projects.core.ui)
    api(projects.core.desingsystem)
    api(projects.core.domain)
    api(projects.core.model)
}