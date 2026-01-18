package com.biometriaaplicada.core.domain.usescase

import com.biometriaaplicada.notes.core.data.repository.INotesRepository
import javax.inject.Inject

class SearchNotesUseCase @Inject constructor(
    private val repository: INotesRepository
) {
    operator fun invoke(query: String) = repository.searchNotes(query)
}