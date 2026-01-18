package com.biometriaaplicada.notes.core.data.repository

import com.biometriaaplicada.core.database.dao.INotesDao
import com.biometriaaplicada.notes.core.data.mapper.toDomain
import com.biometriaaplicada.notes.core.data.mapper.toEntity
import com.biometriaaplicada.notes.core.model.notes.NoteModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NotesRepositoryImp @Inject constructor(private val dao: INotesDao) : INotesRepository {

    override suspend fun saveNote(note: NoteModel) = dao.insertNote(note.toEntity())

    override suspend fun updateNote(note: NoteModel) = dao.updateNote(note.toEntity())

    override fun getNotes(): Flow<List<NoteModel>> = dao.getActiveNotes().map { entities ->
        entities.map { it.toDomain() }
    }

    override suspend fun getNoteById(noteId: Long): NoteModel? = dao.getNoteById(noteId)?.toDomain()

    override fun getFavoriteNotes(): Flow<List<NoteModel>> =
        dao.getFavoriteNotes().map { it.map { entity -> entity.toDomain() } }

    override fun getDeletedNotes(): Flow<List<NoteModel>> = dao.getDeletedNotes()
            .map { it.map { entity -> entity.toDomain() } }

    override fun searchNotes(query: String): Flow<List<NoteModel>> =
        dao.searchNotes(query).map { it.map { entity -> entity.toDomain() } }

    override suspend fun moveNoteToTrash(noteId: Long) =
        dao.moveToTrash(noteId)

    override suspend fun restoreNote(noteId: Long) =
        dao.restoreNote(noteId)

    override suspend fun deleteAllTrashedNotes() = dao.deleteAllTrashedNotes()

    override suspend fun setFavorite(noteId: Long, isFavorite: Boolean) {
        dao.updateFavorite(noteId, isFavorite)
    }
}