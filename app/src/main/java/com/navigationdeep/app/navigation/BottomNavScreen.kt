package com.navigationdeep.app.navigation

sealed class BottomNavScreen(val route: String, val label: String) {
    object Home : BottomNavScreen("home_graph", "Home")
    object Explore : BottomNavScreen("explore_graph", "Explore")
    object Profile : BottomNavScreen("profile_graph", "Profile")

    companion object {
        val items = listOf(Home, Explore, Profile)
    }
}