package com.biometriaaplicada.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.biometriaaplicada.core.desingsystem.component.NoteImage

@Composable
fun ImageList(
    modifier: Modifier = Modifier,
    imageUris: List<String>,
    onRemoveImage: (String) -> Unit,
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        itemsIndexed(
            items = imageUris,
            key = { index, uri -> "$uri-$index" }
        ) { _, uri ->
            NoteImage(imageUri = uri, onRemove = onRemoveImage)
        }
    }
}