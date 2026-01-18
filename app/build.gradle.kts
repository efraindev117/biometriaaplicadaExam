import org.gradle.kotlin.dsl.implementation

plugins {
    alias(libs.plugins.notes.android.application)
    alias(libs.plugins.notes.android.application.compose)
    alias(libs.plugins.notes.android.hilt)
}

android {
    namespace = "com.biometriaaplicada.notes"

    defaultConfig {
        applicationId = "com.biometriaaplicada.notes"
        versionCode = 1
        versionName = "0.0.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
        }
    }

}

dependencies {
    implementation(projects.feature.listHome)
    implementation(projects.feature.trash)
    implementation(projects.core.desingsystem)

    implementation(libs.androidx.core.splashscreen)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.runtime)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    implementation(libs.androidx.navigation.compose)
}
