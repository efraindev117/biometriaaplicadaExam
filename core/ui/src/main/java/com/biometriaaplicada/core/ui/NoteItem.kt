package com.biometriaaplicada.core.ui

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.biometriaaplicada.core.desingsystem.R
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_fav_on
import com.biometriaaplicada.notes.core.common.utils.formatTimestampToDateString
import com.biometriaaplicada.notes.core.model.notes.NoteModel

@Composable
fun NotesList(
    notes: List<NoteModel>,
    modifier: Modifier = Modifier,
    onNoteClick: (Long) -> Unit,
    onNoteLongClick: (Long) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = notes,
            key = { it.id }
        ) { note ->
            val hasImages = note.imageUri?.isNotEmpty() == true
            val hasAudio = note.audioUri?.isNotEmpty() == true
            NotesItem(
                modifier = Modifier.animateItem(
                    fadeInSpec = null, fadeOutSpec = null, placementSpec = spring(
                        stiffness = Spring.StiffnessMediumLow,
                        visibilityThreshold = IntOffset.VisibilityThreshold
                    )
                ),
                noteId = note.id,
                titleNote = note.title,
                bodyNote = note.content,
                dateCreation = note.createdAt,
                isFavorite = if (note.isFavorite) true else false,
                showIcon = hasImages || hasAudio,
                onClick = onNoteClick,
                onLongClick = onNoteLongClick
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun NotesItem(
    noteId: Long,
    modifier: Modifier = Modifier,
    titleNote: String,
    bodyNote: String,
    showIcon: Boolean = false,
    isFavorite: Boolean = false,
    dateCreation: Long,
    onLongClick: (Long) -> Unit,
    onClick: (Long) -> Unit
) {
    val haptics = LocalHapticFeedback.current

    Column(
        modifier = modifier
            .width(120.dp)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .combinedClickable(
                    onClick = { onClick(noteId) },
                    onLongClick = {
                        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        onLongClick(noteId)
                    }
                ),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow
            ),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 6.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                modifier = Modifier.padding(8.dp),
                maxLines = 6,
                overflow = TextOverflow.Ellipsis,
                text = bodyNote,
                style = MaterialTheme.typography.labelSmall
            )
            if (showIcon) {
                Box(
                    modifier = modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_media),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = modifier.size(50.dp)
                    )
                }
            }
        }

        Text(
            modifier = Modifier
                .padding(top = 6.dp)
                .fillMaxWidth(),
            maxLines = 2,
            textAlign = TextAlign.Center,
            overflow = TextOverflow.Ellipsis,
            text = titleNote,
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelLarge
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                modifier = Modifier,
                maxLines = 1,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis,
                text = formatTimestampToDateString(dateCreation),
                color = Color.Gray,
                style = MaterialTheme.typography.labelSmall
            )
            if (isFavorite) {
                Icon(
                    modifier = modifier
                        .size(25.dp)
                        .padding(start = 8.dp),
                    imageVector = ic_fav_on,
                    contentDescription = null,
                    tint = Color.Red
                )
            }
        }
    }
}

