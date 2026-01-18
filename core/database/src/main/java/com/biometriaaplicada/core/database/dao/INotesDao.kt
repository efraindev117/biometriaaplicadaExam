package com.biometriaaplicada.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.biometriaaplicada.core.database.model.NotesEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface INotesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NotesEntity)

    @Update
    suspend fun updateNote(note: NotesEntity)

    @Query(
        """
        SELECT * FROM notes
        WHERE isDeleted = 0
        ORDER BY updatedAt DESC
    """
    )
    fun getActiveNotes(): Flow<List<NotesEntity>>

    @Query(
        """
        SELECT * FROM notes
        WHERE isDeleted = 0 AND isFavorite = 1
        ORDER BY updatedAt DESC
    """
    )
    fun getFavoriteNotes(): Flow<List<NotesEntity>>

    @Query(
        """
        SELECT * FROM notes
        WHERE isDeleted = 1
        ORDER BY deletedAt DESC
    """
    )
    fun getDeletedNotes(): Flow<List<NotesEntity>>

    @Query("SELECT * FROM notes WHERE id = :noteId")
    suspend fun getNoteById(noteId: Long): NotesEntity?

    @Query(
        """
        SELECT * FROM notes
        WHERE isDeleted = 0
        AND (title LIKE '%' || :query || '%' 
             OR content LIKE '%' || :query || '%')
        ORDER BY updatedAt DESC
    """
    )
    fun searchNotes(query: String): Flow<List<NotesEntity>>


    @Query(
        """
        UPDATE notes
        SET isDeleted = 1,
            deletedAt = :deletedAt,
            updatedAt = :deletedAt
        WHERE id = :noteId
    """
    )
    suspend fun moveToTrash(noteId: Long, deletedAt: Long = System.currentTimeMillis())

    @Query(
        """
        UPDATE notes
        SET isDeleted = 0,
            deletedAt = NULL,
            updatedAt = :restoredAt
        WHERE id = :noteId
    """
    )
    suspend fun restoreNote(noteId: Long, restoredAt: Long = System.currentTimeMillis())

    @Query("DELETE FROM notes WHERE isDeleted = 1")
    suspend fun deleteAllTrashedNotes()

    @Query(
        """
        UPDATE notes
        SET isFavorite = :isFavorite,
            updatedAt = :updatedAt
        WHERE id = :noteId
    """
    )
    suspend fun updateFavorite(
        noteId: Long,
        isFavorite: Boolean,
        updatedAt: Long = System.currentTimeMillis()
    )
}