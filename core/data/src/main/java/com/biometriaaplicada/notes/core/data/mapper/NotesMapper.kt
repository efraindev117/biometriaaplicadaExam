package com.biometriaaplicada.notes.core.data.mapper

import com.biometriaaplicada.core.database.model.NotesEntity
import com.biometriaaplicada.notes.core.model.notes.NoteModel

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

fun NoteModel.toEntity(): NotesEntity =
    NotesEntity(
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