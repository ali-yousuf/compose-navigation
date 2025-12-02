package com.navigationdeep.app.navigation

sealed class Screen(val route: String) {

    object Home : Screen("home")

    object List : Screen("list")

    object Detail : Screen("detail/{id}") {
        fun createRoute(id: Int) = "detail/$id"
    }
}
