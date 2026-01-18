package com.biometriaaplicada.feature.list_home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.biometriaaplicada.core.domain.usescase.NotesUsesCase
import com.biometriaaplicada.feature.list_home.state.NotesListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesListViewModel @Inject constructor(private val notesUsesCase: NotesUsesCase) :
    ViewModel() {
    private val _uiState = MutableStateFlow(NotesListUiState())
    val uiState: StateFlow<NotesListUiState> = _uiState.asStateFlow()

    init {
        observeNotes()
    }

    private fun observeNotes() {
        viewModelScope.launch {
            notesUsesCase.getNotes()
                .collect { notes ->
                    _uiState.update {
                        it.copy(notes = notes)
                    }
                }
        }
    }

    fun onNoteLongClick(noteId: Long) {
        viewModelScope.launch {
            notesUsesCase.moveNoteToTrash(noteId)
        }
    }
}