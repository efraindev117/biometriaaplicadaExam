package com.biometriaaplicada.feature.trash.state

import com.biometriaaplicada.notes.core.model.notes.NoteModel

data class TrashNotesUiState(
    val notes: List<NoteModel> = emptyList(),
    val isEmpty: Boolean = true
)