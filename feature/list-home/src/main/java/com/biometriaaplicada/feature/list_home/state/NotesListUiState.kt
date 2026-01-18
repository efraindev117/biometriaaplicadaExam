package com.biometriaaplicada.feature.list_home.state

import com.biometriaaplicada.notes.core.model.notes.NoteModel

data class NotesListUiState(
    val notes: List<NoteModel> = emptyList(),
    val isSelectionMode: Boolean = false,
    val selectedNoteIds: Set<Long> = emptySet()
)
