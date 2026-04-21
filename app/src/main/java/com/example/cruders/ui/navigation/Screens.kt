package com.example.cruders.ui.navigation

sealed class Screens(val route: String) {
    object Welcome : Screens("welcome_screen")
    object Login : Screens("login_screen")
    object Register : Screens("register_screen")
    object GameList : Screens("game_list_screen")
    object Cart : Screens("cart_screen")
    object Profile : Screens("profile_screen")
    object GameDetail : Screens("game_detail_screen/{gameId}") {
        fun createRoute(gameId: Int) = "game_detail_screen/$gameId"
    }
}