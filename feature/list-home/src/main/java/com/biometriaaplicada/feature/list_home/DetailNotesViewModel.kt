package com.biometriaaplicada.feature.list_home

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.biometriaaplicada.core.domain.usescase.NotesUsesCase
import com.biometriaaplicada.feature.list_home.state.DetailNotesUiState
import com.biometriaaplicada.notes.core.model.notes.NoteModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailNotesViewModel @Inject constructor(
    private val notesUsesCase: NotesUsesCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val noteId: Long? = savedStateHandle["noteId"]

    private val _uiState = MutableStateFlow(
        DetailNotesUiState()
    )
    val uiState: StateFlow<DetailNotesUiState> = _uiState.asStateFlow()

    fun onTitleChange(value: String) {
        _uiState.update { it.copy(title = value) }
    }

    fun onContentChange(value: String) {
        _uiState.update { it.copy(content = value) }
    }

    fun onImageSelected(uri: String) {
        _uiState.update {
            it.copy(
                imageUris = it.imageUris + uri
            )
        }
    }

    fun removeImage(uri: String) {
        _uiState.update {
            it.copy(
                imageUris = it.imageUris.filterNot { it == uri }
            )
        }
    }

    fun onAudioSelected(uri: String) {
        _uiState.update {
            it.copy(audioUri = uri)
        }
    }

    fun removeAudio() {
        _uiState.update {
            it.copy(audioUri = null)
        }
    }

    fun saveNote() = viewModelScope.launch {
        val state = _uiState.value
        if (state.title.isBlank() &&
            state.content.isBlank() &&
            state.imageUris.isEmpty() &&
            state.audioUri == null
        ) {
            return@launch
        }

        val now = System.currentTimeMillis()
        val note = NoteModel(
            id = noteId ?: 0L,
            title = state.title.trim(),
            content = state.content.trim(),
            imageUri = state.imageUris.takeIf { it.isNotEmpty() },
            audioUri = state.audioUri,
            isFavorite = state.isFavorite,
            isDeleted = false,
            createdAt = now,
            updatedAt = now,
            deletedAt = null
        )

        if (noteId == null) {
            notesUsesCase.saveNote(note)
        } else {
            notesUsesCase.updateNote(note)
        }
    }

    fun toggleFavorite() {
        _uiState.update {
            it.copy(isFavorite = !it.isFavorite)
        }
    }

    init {
        if (noteId != null) {
            loadNote(noteId)
        }
    }
    fun loadNote(id: Long) {
        viewModelScope.launch {
            notesUsesCase.getNotes()
                .map { notes -> notes.firstOrNull { it.id == id } }
                .filterNotNull()
                .collect { note ->
                    _uiState.update {
                        it.copy(
                            title = note.title,
                            content = note.content,
                            imageUris = note.imageUri ?: emptyList(),
                            audioUri = note.audioUri,
                            isFavorite = note.isFavorite
                        )
                    }
                }
        }
    }
}
