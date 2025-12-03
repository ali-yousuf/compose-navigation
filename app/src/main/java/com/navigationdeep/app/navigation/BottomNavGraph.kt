package com.navigationdeep.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.navigationdeep.app.ui.screens.ExploreScreen
import com.navigationdeep.app.ui.screens.HomeScreen
import com.navigationdeep.app.ui.screens.ListScreen
import com.navigationdeep.app.ui.screens.ProfileScreen


@Composable
fun BottomNavGraph(
    navController: NavHostController,
    onNavigateToDetail: (Int) -> Unit,
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavScreen.Home.route,
    ) {

        // HOME GRAPH (contains nested navigation)
        navigation(
            startDestination = "home",
            route = BottomNavScreen.Home.route
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToList = {
                        navController.navigate(Screen.List.route)
                    }
                )
            }

            composable(Screen.List.route) {
                ListScreen(
                    onNavigateToDetail = onNavigateToDetail
                )
            }
        }

        // EXPLORE GRAPH
        navigation(
            startDestination = "explore",
            route = BottomNavScreen.Explore.route
        ) {
            composable("explore") { ExploreScreen() }
        }

        // PROFILE GRAPH
        navigation(
            startDestination = "profile",
            route = BottomNavScreen.Profile.route
        ) {
            composable("profile") { ProfileScreen() }
        }
    }
}
