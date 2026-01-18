package com.biometriaaplicada.notes.core.data.di

import com.biometriaaplicada.notes.core.data.repository.INotesRepository
import com.biometriaaplicada.notes.core.data.repository.NotesRepositoryImp
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {
    @Binds
    abstract fun bindNotesRepository(notesRepositoryImp: NotesRepositoryImp): INotesRepository
}