package com.biometriaaplicada.feature.trash.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.navigation

const val TRASH_GRAPH = "trash-graph"

fun NavGraphBuilder.trashGraph() {
    navigation(
        route = TRASH_GRAPH,
        startDestination = TRASH_ROUTE
    ) {
        trashNotesScreen()
    }
}