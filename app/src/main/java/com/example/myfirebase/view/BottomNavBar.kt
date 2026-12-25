package com.example.myfirebase.view

import androidx.compose.foundation.bottomnavigation.BottomNavigation
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.maximumSize
import androidx.compose.material3.BottomNavigationItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.bottomnavigationboard.BottomNavigationBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SoftwareFont
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myfirebase.view.route.DestinasiDetail.routeWithArgs
import com.example.myfirebase.view.route.DestinasiEdit.routeWithArgs
import com.example.myfirebase.view.route.DestinasiEntry.route
import com.example.myfirebase.view.route.DestinasiHome.route

@Composable
fun BottomNavBar(
    selectedDestination: MutableIntState,
    onDestinationChanged: (Int) -> Unit
) {
    BottomNavigation(
        selectedItemIndex = selectedDestination.value,
        onItemSelected = { onDestinationChanged(it); selectedDestination.value = it },
        modifier = Modifier.fillMaxSize()
    ) {
        item(
            id = 0,
            label = { Text("Home") },
            icon = { Icon(
                imageVector = Icons.Default.Home,
                contentDescription = "Home"
            ) }
        )
        item(
            id = 1,
            label = { Text("Entry") },
            icon = { Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add"
            ) }
        )
        item(
            id = 2,
            label = { Text("Detail") },
            icon = { Icon(
                imageVector = Icons.Default.Info,
                contentDescription = "Detail"
            ) }
        )
    }
}