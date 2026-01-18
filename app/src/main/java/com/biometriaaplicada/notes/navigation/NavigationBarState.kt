package com.biometriaaplicada.notes.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.biometriaaplicada.feature.list_home.navigation.HOME_GRAPH
import com.biometriaaplicada.feature.list_home.navigation.HOME_ROUTE
import com.biometriaaplicada.feature.trash.navigation.TRASH_GRAPH
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


@Stable
internal class NavigationBarState(private val navController: NavController) {
    private val navigationBarRoutes = listOf(
        HOME_GRAPH,
        TRASH_GRAPH
    )

    private val routeTitles = mapOf(
        HOME_ROUTE to "Hello"
    )

    @SuppressLint("RestrictedApi")
    fun isRouteSelected(route: String): Flow<Boolean> {
        return navController.currentBackStack.map { backStack ->
            backStack.map { it.destination.route }
                .lastOrNull { navigationBarRoutes.contains(it) }
                .let { it == route }
        }
    }

    @SuppressLint("RestrictedApi")
    fun currentScreenTitle(): Flow<String?> {
        return navController.currentBackStack.map { backStack ->
            val currentRoute = backStack.map { it.destination.route }
                .lastOrNull { navigationBarRoutes.contains(it) }
            routeTitles[currentRoute]
        }
    }

    fun openRoute(route: String) {
        navController.navigate(route = route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }
}

@Composable
internal fun rememberNavigationBarState(navController: NavController): NavigationBarState {
    return remember(navController) {
        NavigationBarState(navController)
    }
}