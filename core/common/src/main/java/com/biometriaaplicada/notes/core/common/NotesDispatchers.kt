package com.biometriaaplicada.notes.core.common

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class Dispatcher(val notesDispatcher: NotesDispatchers)

enum class NotesDispatchers {
    Default,
    IO,
}