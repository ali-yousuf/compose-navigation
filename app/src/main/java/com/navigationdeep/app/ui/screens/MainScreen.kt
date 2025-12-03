package com.navigationdeep.app.ui.screens

import android.annotation.SuppressLint
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.navigationdeep.app.navigation.BottomNavGraph
import com.navigationdeep.app.navigation.BottomNavScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen(onNavigateToDetail: (Int) -> Unit) {
    val navController = rememberNavController()
    val backstackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backstackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                BottomNavScreen.items.forEach { screen ->

                    val selected = currentDestination?.hierarchy?.any {
                        it.route == screen.route
                    } == true

                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {

                                // ensures no duplicate destinations
                                launchSingleTop = true

                                // pop only up to root, saving state
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }

                                // restore tab-specific stack
                                restoreState = true
                            }
                        },
                        label = { Text(screen.label) },
                        icon = {}
                    )
                }
            }
        }
    ) {
        BottomNavGraph(
            navController = navController,
            onNavigateToDetail = onNavigateToDetail
        )
    }
}
