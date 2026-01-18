package com.biometriaaplicada.feature.list_home.navigation


import androidx.navigation.NavGraphBuilder
import androidx.navigation.navigation


const val HOME_GRAPH = "home-graph"
const val DETAIL_ROUTE = "detail_route"
const val NOTE_ID_ARG = "noteId"
const val DETAIL_ROUTE_WITH_ARG = "$DETAIL_ROUTE/{$NOTE_ID_ARG}"


fun NavGraphBuilder.listHomeGraph(
    goToDetailScreen: (Long?) -> Unit
) {
    navigation(
        route = HOME_GRAPH,
        startDestination = HOME_ROUTE
    ) {
        listHomeScreen(goToDetailScreen)
        noteDetailScreen()
    }
}