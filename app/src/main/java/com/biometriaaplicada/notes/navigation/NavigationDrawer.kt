package com.biometriaaplicada.notes.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DrawerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.biometriaaplicada.core.desingsystem.R
import com.biometriaaplicada.core.desingsystem.component.DailyNavigationDrawerItem
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_trash_off
import com.biometriaaplicada.core.desingsystem.icon.NotesIcons.ic_trash_on
import com.biometriaaplicada.feature.trash.navigation.TRASH_GRAPH
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun NavigationDrawer(
    modifier: Modifier,
    navController: NavController,
    drawerState: DrawerState,
    scope: CoroutineScope
) {
    val state = rememberNavigationBarState(navController = navController)
    val isTrashNotesSelected by state.isRouteSelected(TRASH_GRAPH).collectAsState(initial = false)

        Row(
            modifier = modifier
                .padding(start = 30.dp, top = 16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {

            Image(
                modifier = Modifier.size(70.dp),
                painter = painterResource(R.drawable.biometric_logo), contentDescription = ""
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp))


    Column {
        DailyNavigationDrawerItem(
            selected = isTrashNotesSelected,
            onClick = {
                state.openRoute(route = TRASH_GRAPH)
                scope.launch {
                    drawerState.close()
                }
            },
            icon = {
                Icon(
                    imageVector = ic_trash_off,
                    contentDescription = ""
                )
            },
            selectedIcon = {
                Icon(
                    tint = MaterialTheme.colorScheme.surfaceTint,
                    imageVector = ic_trash_on,
                    contentDescription = ""
                )
            },
            labelText = "Papelera"
        )
    }
}