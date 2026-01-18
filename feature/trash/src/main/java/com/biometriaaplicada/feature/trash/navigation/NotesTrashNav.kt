package com.biometriaaplicada.feature.trash.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.biometriaaplicada.feature.trash.TrashScreen

const val TRASH_ROUTE = "trash_route"

internal fun NavGraphBuilder.trashNotesScreen() {
    composable(route = TRASH_ROUTE) {
        TrashScreen()
    }
}