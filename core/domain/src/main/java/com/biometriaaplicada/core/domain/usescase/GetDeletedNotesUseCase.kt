package com.biometriaaplicada.core.domain.usescase

import com.biometriaaplicada.notes.core.data.repository.INotesRepository
import javax.inject.Inject

class GetDeletedNotesUseCase @Inject constructor(
    private val repository: INotesRepository
) {
    operator fun invoke() = repository.getDeletedNotes()
}
