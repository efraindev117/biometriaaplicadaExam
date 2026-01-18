package com.biometriaaplicada.feature.list_home.state


data class DetailNotesUiState(
    val title: String = "",
    val content: String = "",
    val imageUris: List<String> = emptyList(),
    val audioUri: String? = null,
    val isFavorite: Boolean = false,
    val isSaved: Boolean = false,
)
