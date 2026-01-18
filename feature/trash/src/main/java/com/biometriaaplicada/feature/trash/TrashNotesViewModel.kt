package com.biometriaaplicada.feature.trash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.biometriaaplicada.core.domain.usescase.NotesUsesCase
import com.biometriaaplicada.feature.trash.state.TrashNotesUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TrashNotesViewModel @Inject constructor(private val notesUsesCase: NotesUsesCase) :
    ViewModel() {
    private val _uiState = MutableStateFlow(TrashNotesUiState())
    val uiState: StateFlow<TrashNotesUiState> = _uiState.asStateFlow()

    init {
        observeDeletedNotes()
    }

    private fun observeDeletedNotes() {
        viewModelScope.launch {
            notesUsesCase.getDeletedNotes()
                .collect { notes ->
                    _uiState.update {
                        it.copy(
                            notes = notes,
                            isEmpty = notes.isEmpty()
                        )
                    }
                }
        }
    }

    fun deleteAll() {
        viewModelScope.launch {
            notesUsesCase.deleteAllTrashedNotes()
        }
    }


    fun restoreNotes(noteId: Long) {
        viewModelScope.launch {
            notesUsesCase.restoreNote(noteId = noteId)
        }
    }
}