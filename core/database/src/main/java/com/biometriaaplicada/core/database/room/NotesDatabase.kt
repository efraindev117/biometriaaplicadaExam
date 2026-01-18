package com.biometriaaplicada.core.database.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.biometriaaplicada.core.database.dao.INotesDao
import com.biometriaaplicada.core.database.model.NotesEntity

@Database(
    entities = [NotesEntity::class],
    version = 1
)
@TypeConverters(Converters::class)
abstract class NotesDatabase: RoomDatabase() {
    abstract fun dao(): INotesDao
}