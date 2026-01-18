package com.biometriaaplicada.notes.core.data.repository

import com.biometriaaplicada.notes.core.model.notes.NoteModel
import kotlinx.coroutines.flow.Flow

interface INotesRepository {

    suspend fun saveNote(note: NoteModel)

    suspend fun updateNote(note: NoteModel)

    fun getNotes(): Flow<List<NoteModel>>

    suspend fun getNoteById(noteId: Long): NoteModel?

    fun getFavoriteNotes(): Flow<List<NoteModel>>

    fun getDeletedNotes(): Flow<List<NoteModel>>

    fun searchNotes(query: String): Flow<List<NoteModel>>

    suspend fun moveNoteToTrash(noteId: Long)

    suspend fun restoreNote(noteId: Long)

    suspend fun deleteAllTrashedNotes()

    suspend fun setFavorite(noteId: Long, isFavorite: Boolean)
}