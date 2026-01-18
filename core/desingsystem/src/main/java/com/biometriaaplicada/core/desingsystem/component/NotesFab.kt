package com.biometriaaplicada.core.desingsystem.component

import androidx.annotation.StringRes
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import com.biometriaaplicada.core.desingsystem.R
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_addNote
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_delete_all

enum class NotesFabType(
    val icon: ImageVector,
    @StringRes val textRes: Int,
) {
    ADD_NOTE(
        icon = ic_addNote,
        textRes = R.string.str_fab_new_note,
    ),
    DELETE_ALL(
        icon = ic_delete_all,
        textRes = R.string.str_fab_delete_trash,
    )
}

@Composable
fun NotesFab(
    type: NotesFabType,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    ExtendedFloatingActionButton(
        modifier = modifier,
        onClick = onClick,
        icon = {
            Icon(
                imageVector = type.icon,
                contentDescription = null
            )
        },
        text = {
            Text(text = stringResource(type.textRes))
        }
    )
}