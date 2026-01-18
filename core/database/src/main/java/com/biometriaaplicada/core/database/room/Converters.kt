package com.biometriaaplicada.core.database.room

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromImageList(images: List<String>?): String? {
        return images?.joinToString("|")
    }

    @TypeConverter
    fun toImageList(images: String?): List<String>? {
        return images
            ?.takeIf { it.isNotBlank() }
            ?.split("|")
    }
}