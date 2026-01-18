package com.biometriaaplicada.feature.list_home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.biometriaaplicada.core.desingsystem.component.NotesFab
import com.biometriaaplicada.core.desingsystem.component.NotesFabType
import com.biometriaaplicada.core.ui.NotesEmptyImage
import com.biometriaaplicada.core.ui.NotesEmptyState
import com.biometriaaplicada.core.ui.NotesList

@Composable
fun NotesListScreen(
    modifier: Modifier = Modifier,
    onAddNoteClick: () -> Unit,
    onNoteClick: (noteId: Long) -> Unit,
    mViewModel: NotesListViewModel = hiltViewModel()
) {
    val uiState by mViewModel.uiState.collectAsState()

    Scaffold(
        floatingActionButton = {
            NotesFab(
                type = NotesFabType.ADD_NOTE,
                onClick = {
                    onAddNoteClick()
                }
            )
        }) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .padding(top = 70.dp)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (uiState.notes.isEmpty()) {
                NotesEmptyImage(state = NotesEmptyState.NOTES)
            } else {
                NotesList(
                    modifier = modifier,
                    notes = uiState.notes,
                    onNoteClick = { noteId ->
                        onNoteClick(noteId)
                    },
                    onNoteLongClick = { noteId ->
                        mViewModel.onNoteLongClick(noteId)
                    }
                )
            }
        }
    }
}
