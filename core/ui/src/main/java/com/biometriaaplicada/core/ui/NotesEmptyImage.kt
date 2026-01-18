package com.biometriaaplicada.core.ui

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.biometriaaplicada.core.ui.R as UiResource
import com.biometriaaplicada.core.desingsystem.R


enum class NotesEmptyState(
    @DrawableRes val iconRes: Int,
    @StringRes val message: Int
) {
    NOTES(
        iconRes = R.drawable.ic_empty_list,
        message = UiResource.string.str_create_firts_note
    ),
    TRASH(
        iconRes = R.drawable.ic_trash,
        message = UiResource.string.str_empty_trash
    )
}
@Composable
fun NotesEmptyImage(
    state: NotesEmptyState,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = modifier
                .size(250.dp)
                .padding(bottom = 16.dp),
            painter = painterResource(state.iconRes),
            contentDescription = null
        )
        Text(
            text = stringResource(id = state.message),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Black,
            textAlign = TextAlign.Center
        )
    }
}