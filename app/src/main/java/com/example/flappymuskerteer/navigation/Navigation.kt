package com.example.flappymuskerteer.navigation

import android.content.Context
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.BottomAppBarDefaults.containerColor
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import okhttp3.HttpUrl
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.flappymuskerteer.viewmodel.GameViewModel
import com.example.flappymuskerteer.R
import androidx.navigation.compose.*
import com.example.flappymuskerteer.screen.AboutScreen
import com.example.flappymuskerteer.screen.GameScreen
import com.example.flappymuskerteer.screen.SettingsScreen

private data class NavItem(
    val route: String,
    val icon: ImageVector,
    val label: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GestorNavigation(

){
    val navController = rememberNavController()
    val AboutViewModel: GameViewModel = viewModel()
    val GameViewModel: GameViewModel = viewModel()
    val SettingsScreenViewModel: GameViewModel =viewModel()


    Scaffold(
        containerColor = MaterialTheme.colorScheme.surface,
        topBar ={
            TopAppBar(
                title = {
                    Text("Flappy Simple")
                },
                actions = {
                    IconButton(onClick = {

                    }) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "GitHub")
                    }
                    //Anadir los demas iconos.
                    IconButton(onClick = {


                    }) {
                        Icon(Icons.Default.Email, contentDescription = "Enviar Email")
                    }
                    IconButton(onClick = {

                    }){
                        Icon(Icons.Default.Share, contentDescription = "Compartir")
                    }


                }
            )
        },
        bottomBar = {
            val navController = rememberNavController()
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route


            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ){
                val navItems =
                    listOf(
                        NavItem("Inicio", Icons.Filled.Home, "Home"),
                        NavItem("About", Icons.Filled.Info, "About"),
                        NavItem("Settings",Icons.Filled.Build, "Settings")
                    )
                navItems.forEach{ item ->
                    val selected = currentRoute == item.route
                    NavigationBarItem(
                        icon = {
                                Icon(item.icon, contentDescription = item.label)
                        },
                        label = { Text(item.label, fontSize = 12.sp) },
                        selected = selected,
                        onClick = {
                                navController.navigate(item.route) {
                                    launchSingleTop = true
                                    restoreState = true
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.onSurface,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            indicatorColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "GameScreen",
                    modifier = Modifier .fillMaxSize().padding(innerPadding)
        )
        {
            composable("Home"){GameScreen()}
            composable("About"){AboutScreen(navController)}
            composable("Settings"){SettingsScreen(navController)}
        }
    }

}

