package com.biometriaaplicada.core.desingsystem.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun DailyNavigationDrawerItem(
    modifier: Modifier = Modifier,
    selected: Boolean,
    onClick: () -> Unit,
    labelText: String,
    icon: @Composable () -> Unit,
    animation: @Composable () -> Unit = {},
    selectedIcon: @Composable () -> Unit = icon,
) {
    NavigationDrawerItem(
        modifier = modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
        selected = selected,
        onClick = onClick,
        icon = if (selected) selectedIcon else icon,
        label = {
            Row {
                Text(
                    text = labelText,
                )
                animation()
            }
        },
        colors = NavigationDrawerItemDefaults.colors(
            selectedIconColor = DailyNavigationDefaults.navigationSelectedItemColor(),
            unselectedIconColor = DailyNavigationDefaults.navigationContentColor(),
            selectedTextColor = DailyNavigationDefaults.navigationSelectedItemColor(),
            unselectedTextColor = DailyNavigationDefaults.navigationContentColor(),
        )
    )
}

object DailyNavigationDefaults {
    @Composable
    fun navigationContentColor() = MaterialTheme.colorScheme.onSurfaceVariant

    @Composable
    fun navigationSelectedItemColor() = MaterialTheme.colorScheme.onPrimaryContainer
}
