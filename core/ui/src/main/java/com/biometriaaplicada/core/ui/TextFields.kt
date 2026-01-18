package com.biometriaaplicada.core.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.biometriaaplicada.core.desingsystem.component.TransparentTextField

@Composable
fun NoteTitleTextField(
    title: String,
    onTitleChange: (String) -> Unit
) {
    TransparentTextField(
        value = title,
        onValueChange = onTitleChange,
        placeholder = "Título",
        singleLine = true,
        textStyle = MaterialTheme.typography.headlineSmall.copy(
            fontWeight = FontWeight.SemiBold
        ),
        modifier = Modifier.fillMaxWidth()
    )
}


@Composable
fun NoteContentTextField(
    content: String,
    onContentChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TransparentTextField(
        value = content,
        onValueChange = onContentChange,
        placeholder = "Empieza a escribir...",
        textStyle = MaterialTheme.typography.bodyLarge,
        modifier = modifier.fillMaxSize()
    )
}