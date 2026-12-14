package uz.mypush.ai.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import uz.mypush.ai.ui.screens.HomeScreen
import uz.mypush.ai.ui.screens.PlaceholderScreen
import uz.mypush.ai.ui.screens.WorkoutScreen
import uz.mypush.ai.ui.theme.Black
import uz.mypush.ai.ui.theme.Green
import uz.mypush.ai.ui.theme.SurfaceDark
import uz.mypush.ai.ui.theme.TextGray

private data class Tab(val route: String, val label: String, val icon: ImageVector)

private val tabs = listOf(
    Tab("home", "Bosh sahifa", Icons.Filled.Home),
    Tab("history", "Tarix", Icons.AutoMirrored.Filled.List),
    Tab("stats", "Statistika", Icons.Filled.DateRange),
    Tab("records", "Rekordlar", Icons.Filled.Star)
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    Scaffold(
        containerColor = Black,
        bottomBar = {
            if (currentRoute != "workout") {
                NavigationBar(containerColor = SurfaceDark) {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Black,
                                selectedTextColor = Green,
                                indicatorColor = Green,
                                unselectedIconColor = TextGray,
                                unselectedTextColor = TextGray
                            )
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding),
            enterTransition = { fadeIn() },
            exitTransition = { fadeOut() },
            popEnterTransition = { fadeIn() },
            popExitTransition = { fadeOut() }
        ) {
            composable("home") {
                HomeScreen(onStart = { navController.navigate("workout") })
            }
            composable("history") {
                PlaceholderScreen("Tarix", "Mashqlar tarixi 5-bosqichda qo'shiladi")
            }
            composable("stats") {
                PlaceholderScreen("Statistika", "Grafiklar 6-bosqichda qo'shiladi")
            }
            composable("records") {
                PlaceholderScreen("Rekordlar", "Shaxsiy rekordlar 5-bosqichda qo'shiladi")
            }
            composable("workout") {
                WorkoutScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
