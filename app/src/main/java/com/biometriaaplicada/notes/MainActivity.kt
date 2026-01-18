package com.biometriaaplicada.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.biometriaaplicada.core.desingsystem.theme.AppBrandTheme
import com.biometriaaplicada.feature.list_home.NotesListScreen
import com.biometriaaplicada.notes.navigation.RootHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        splashScreen.setKeepOnScreenCondition { false }
        enableEdgeToEdge()
        setContent {
            AppBrandTheme {
                RootHost()
            }
        }
    }
}
