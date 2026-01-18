package com.biometriaaplicada.core.desingsystem.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

@Composable
fun TransparentTextField(
    value: String,
    onValueChange: (String) -> Unit,
    textStyle: TextStyle,
    placeholder: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = false
) {
    val transparent = Color.Transparent
    TextField(
        value = value,
        onValueChange = onValueChange,
        textStyle = textStyle,
        placeholder = { Text(placeholder) },
        singleLine = singleLine,
        modifier = modifier,
        colors = TextFieldDefaults.colors(
            cursorColor = MaterialTheme.colorScheme.primary,
            unfocusedContainerColor = transparent,
            focusedContainerColor = transparent,
            disabledContainerColor = transparent,
            focusedIndicatorColor = transparent,
            unfocusedIndicatorColor = transparent
        ),
    )
}