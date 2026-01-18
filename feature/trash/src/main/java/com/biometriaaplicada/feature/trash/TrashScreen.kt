package com.biometriaaplicada.feature.trash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.biometriaaplicada.core.desingsystem.component.NotesFab
import com.biometriaaplicada.core.desingsystem.component.NotesFabType
import com.biometriaaplicada.core.ui.NotesEmptyImage
import com.biometriaaplicada.core.ui.NotesEmptyState
import com.biometriaaplicada.core.ui.NotesList
import com.biometriaaplicada.notes.core.common.utils.showToast

@Composable
fun TrashScreen(
    modifier: Modifier = Modifier,
    mViewModel: TrashNotesViewModel = hiltViewModel()
) {
    val uiState by mViewModel.uiState.collectAsState()
    val context = LocalContext.current
    Scaffold(
        floatingActionButton = {
            NotesFab(
                type = NotesFabType.DELETE_ALL,
                onClick = {
                    mViewModel.deleteAll()
                    context.showToast(message = "Completado")
                }
            )

        }) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(top = 90.dp)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (uiState.notes.isEmpty()) {
                NotesEmptyImage(state = NotesEmptyState.TRASH)
            } else {
                NotesList(
                    modifier = modifier,
                    notes = uiState.notes,
                    onNoteClick = { noteId ->
                        context.showToast(message = "Manten presionado para restaurar")
                    },
                    onNoteLongClick = { noteId ->
                        mViewModel.restoreNotes(noteId)
                        context.showToast(message = "Nota restaurada")
                    }
                )
            }
        }
    }
}