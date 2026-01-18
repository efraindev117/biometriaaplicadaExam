package com.biometriaaplicada.core.ui

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_pause
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_play

@Composable
fun AudioPlayer(
    modifier: Modifier = Modifier,
    audioUri: String,
    onRemove: () -> Unit,
    context: Context
) {
    var isPlaying by remember { mutableStateOf(false) }

    val mediaPlayer = remember {
        MediaPlayer()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "audioIndicator")
    val dotAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800),
            repeatMode = RepeatMode.Reverse
        ),
        label = "dotAlpha"
    )

    DisposableEffect(audioUri) {
        mediaPlayer.setDataSource(context, Uri.parse(audioUri))
        mediaPlayer.prepare()

        mediaPlayer.setOnCompletionListener {
            isPlaying = false
        }

        onDispose {
            mediaPlayer.release()
        }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp)
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(24.dp)
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = {
                if (isPlaying) {
                    mediaPlayer.pause()
                } else {
                    mediaPlayer.start()
                }
                isPlaying = !isPlaying
            }
        ) {
            Icon(
                imageVector = if (isPlaying) ic_pause else ic_play,
                contentDescription = null
            )
        }

        Spacer(Modifier.width(8.dp))

        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isPlaying) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(
                            color = Color.Red.copy(alpha = dotAlpha),
                            shape = CircleShape
                        )
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Reproduciendo audio",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                Text(
                    text = "Audio adjunto",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        IconButton(onClick = onRemove) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Eliminar audio"
            )
        }
    }
}
