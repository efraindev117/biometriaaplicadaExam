package com.biometriaaplicada.core.database.di

import android.content.Context
import androidx.room.Room
import com.biometriaaplicada.core.database.dao.INotesDao
import com.biometriaaplicada.core.database.room.NotesDatabase
import com.biometriaaplicada.notes.core.common.utils.Constants.DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideNotesDatabase(@ApplicationContext context: Context): NotesDatabase =
        Room.databaseBuilder(
            context = context,
            name = DATABASE_NAME,
            klass = NotesDatabase::class.java
        ).build()

    @Provides
    fun provideNotesDao(db: NotesDatabase): INotesDao = db.dao()
}