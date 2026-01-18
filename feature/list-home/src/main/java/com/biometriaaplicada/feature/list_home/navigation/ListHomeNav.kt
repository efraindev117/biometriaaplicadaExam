package com.biometriaaplicada.feature.list_home.navigation

import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.biometriaaplicada.feature.list_home.DetailNotesScreen
import com.biometriaaplicada.feature.list_home.NotesListScreen

const val HOME_ROUTE = "home_route"

internal fun NavGraphBuilder.listHomeScreen(
    goToDetailScreen: (Long?) -> Unit
) {
    composable(route = HOME_ROUTE) {
        NotesListScreen(
            onAddNoteClick = { goToDetailScreen(null) },
            onNoteClick = { noteId -> goToDetailScreen(noteId) }
        )
    }
}

internal fun NavGraphBuilder.noteDetailScreen() {
    composable(
        route = DETAIL_ROUTE
    ) {
        DetailNotesScreen(noteId = null)
    }

    composable(
        route = DETAIL_ROUTE_WITH_ARG,
        arguments = listOf(
            navArgument(NOTE_ID_ARG) {
                type = NavType.LongType
            }
        )
    ) { backStackEntry ->
        val noteId = backStackEntry.arguments?.getLong(NOTE_ID_ARG)
        DetailNotesScreen(noteId = noteId)
    }
}