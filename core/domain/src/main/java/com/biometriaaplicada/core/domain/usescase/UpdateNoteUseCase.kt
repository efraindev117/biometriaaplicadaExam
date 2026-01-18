package com.biometriaaplicada.core.domain.usescase

import com.biometriaaplicada.notes.core.common.Dispatcher
import com.biometriaaplicada.notes.core.common.NotesDispatchers
import com.biometriaaplicada.notes.core.data.repository.INotesRepository
import com.biometriaaplicada.notes.core.model.notes.NoteModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UpdateNoteUseCase @Inject constructor(
    private val repository: INotesRepository,
    @Dispatcher(NotesDispatchers.IO)
    private val dispatcher: CoroutineDispatcher
) {

    suspend operator fun invoke(note: NoteModel) = withContext(dispatcher) {
        repository.updateNote(note = note)
    }

}
