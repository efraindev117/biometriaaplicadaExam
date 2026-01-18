package com.biometriaaplicada.core.domain.usescase

import com.biometriaaplicada.notes.core.common.Dispatcher
import com.biometriaaplicada.notes.core.common.NotesDispatchers
import com.biometriaaplicada.notes.core.data.repository.INotesRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

class SetFavoriteNoteUseCase @Inject constructor(
    private val repository: INotesRepository,
    @Dispatcher(NotesDispatchers.IO)
    private val dispatcher: CoroutineDispatcher
) {
    suspend operator fun invoke(noteId: Long, isFavorite: Boolean) = withContext(dispatcher) {
            repository.setFavorite(noteId, isFavorite)
        }
}
