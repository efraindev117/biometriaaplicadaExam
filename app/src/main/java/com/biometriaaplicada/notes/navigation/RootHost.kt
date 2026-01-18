package com.biometriaaplicada.notes.navigation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.biometriaaplicada.core.desingsystem.animations.screenFadeIn
import com.biometriaaplicada.core.desingsystem.animations.screenFadeOut
import com.biometriaaplicada.core.desingsystem.animations.screenSlideIn
import com.biometriaaplicada.core.desingsystem.animations.screenSlideOut
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_menu_burger_close
import com.biometriaaplicada.feature.list_home.navigation.DETAIL_ROUTE
import com.biometriaaplicada.feature.list_home.navigation.HOME_GRAPH
import com.biometriaaplicada.feature.list_home.navigation.listHomeGraph
import com.biometriaaplicada.feature.trash.navigation.trashGraph
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RootHost(
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination?.route
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.fillMaxWidth(0.75f)
            ) {
                NavigationDrawer(
                    modifier = modifier,
                    navController = navController,
                    drawerState = drawerState,
                    scope = scope,
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                val showTopBar =
                    currentDestination?.startsWith(DETAIL_ROUTE) == true
                if (showTopBar){

                }else{
                    CenterAlignedTopAppBar(
                        title = { Text("Notes Exam") },
                        navigationIcon = {
                            IconButton(onClick = {
                                scope.launch { drawerState.open() }
                            }) {
                                Icon(
                                    imageVector = ic_menu_burger_close,
                                    contentDescription = "Menu"
                                )
                            }
                        }
                    )
                }
            }
        ) { paddingValues ->
            NavHost(
                modifier = modifier,
                navController = navController,
                startDestination = HOME_GRAPH,
                enterTransition = { screenSlideIn() },
                exitTransition = { screenFadeOut() },
                popEnterTransition = { screenFadeIn() },
                popExitTransition = { screenSlideOut() }
            ) {
                listHomeGraph(
                    goToDetailScreen = { noteId ->
                        val route = noteId?.let {
                            "$DETAIL_ROUTE/$it"
                        } ?: DETAIL_ROUTE
                        navController.navigate(route)
                    }
                )
                trashGraph()
            }
        }
    }
}