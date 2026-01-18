package com.biometriaaplicada.notes.core.model.notes

data class NoteModel(
    val id: Long,
    val title: String,
    val content: String,
    val imageUri:  List<String>?,
    val audioUri: String?,
    val isFavorite: Boolean,
    val isDeleted: Boolean,
    val createdAt: Long,
    val updatedAt: Long,
    val deletedAt: Long?
)
