package com.biometriaaplicada.feature.list_home

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.biometriaaplicada.core.desingsystem.component.NoteImage
import com.biometriaaplicada.core.desingsystem.component.NotesIconButton
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_add_image
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_fav_off
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_fav_on
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_mic
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_save
import com.biometriaaplicada.core.ui.AudioPlayer
import com.biometriaaplicada.core.ui.NoteContentTextField
import com.biometriaaplicada.core.ui.NoteTitleTextField
import com.biometriaaplicada.notes.core.common.utils.showToast

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailNotesScreen(
    modifier: Modifier = Modifier,
    noteId: Long?,
    mViewModel: DetailNotesViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by mViewModel.uiState.collectAsState()
    val imagePickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.OpenDocument()
        ) { uri ->
            uri?.let {
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
                mViewModel.onImageSelected(it.toString())
            }
        }

    val audioPickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri ->
            uri?.let {
                mViewModel.onAudioSelected(it.toString())
            }
        }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    NoteTitleTextField(
                        title = uiState.title,
                        onTitleChange = mViewModel::onTitleChange
                    )
                }
            )
        },
        bottomBar = {
            BottomAppBar(
                actions = {
                    NotesIconButton(
                        icon = ic_save,
                        enabled = uiState.content.isNotEmpty() || uiState.title.isNotEmpty(),
                        onClick = {
                            mViewModel.saveNote()
                            context.showToast("Nota guardada")
                        }
                    )

                    NotesIconButton(
                        icon = ic_add_image,
                        onClick = {
                            imagePickerLauncher.launch(arrayOf("image/*"))
                        }
                    )

                    NotesIconButton(
                        icon = ic_mic,
                        onClick = {
                            audioPickerLauncher.launch("audio/*")
                        }
                    )

                    val favColor by animateColorAsState(
                        targetValue = if (uiState.isFavorite)
                            Color.Red
                        else
                            MaterialTheme.colorScheme.onSurface,
                        label = "favColor"
                    )

                    NotesIconButton(
                        icon = if (uiState.isFavorite) ic_fav_off else ic_fav_on,
                        tint = favColor,
                        onClick = mViewModel::toggleFavorite
                    )
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = modifier
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (uiState.imageUris.isNotEmpty()) {
                itemsIndexed(
                    items = uiState.imageUris,
                    key = { index, uri -> "$uri-$index" }
                ) { _, uri ->
                    NoteImage(
                        imageUri = uri,
                        onRemove = mViewModel::removeImage
                    )
                }
            }
            uiState.audioUri?.let { uri ->
                item {
                    AudioPlayer(
                        audioUri = uri,
                        onRemove = mViewModel::removeAudio,
                        context = context
                    )
                }
            }
            item {
                NoteContentTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    content = uiState.content,
                    onContentChange = mViewModel::onContentChange
                )
            }
        }
    }
}
