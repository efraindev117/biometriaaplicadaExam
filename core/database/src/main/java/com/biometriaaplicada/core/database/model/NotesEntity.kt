package com.biometriaaplicada.core.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.biometriaaplicada.notes.core.common.utils.Constants.TABLE_NOTES_NAME
import com.biometriaaplicada.notes.core.model.notes.NoteModel

@Entity(tableName = TABLE_NOTES_NAME)
data class NotesEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val content: String,
    val imageUri: List<String>? = null,
    val audioUri: String? = null,
    val isFavorite: Boolean = false,
    val isDeleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)

fun NotesEntity.toDomain(): NoteModel = NoteModel(
        id = id,
        title = title,
        content = content,
        imageUri = imageUri,
        audioUri = audioUri,
        isFavorite = isFavorite,
        isDeleted = isDeleted,
        createdAt = createdAt,
        updatedAt = updatedAt,
        deletedAt = deletedAt
)