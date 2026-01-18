package com.biometriaaplicada.core.domain.usescase

import javax.inject.Inject

data class NotesUsesCase @Inject constructor(
    val saveNote: SaveNoteUseCase,
    val updateNote: UpdateNoteUseCase,
    val getNotes: GetNotesUseCase,
    val searchNotes: SearchNotesUseCase,
    val moveNoteToTrash: MoveNoteToTrashUseCase,
    val restoreNote: RestoreNoteUseCase,
    val setFavorite: SetFavoriteNoteUseCase,
    val getDeletedNotes: GetDeletedNotesUseCase,
    val deleteAllTrashedNotes: DeleteAllTrashedNotesUseCase
)