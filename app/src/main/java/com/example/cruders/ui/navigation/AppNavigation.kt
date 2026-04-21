package com.example.cruders.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cruders.ui.screens.CartScreen
import com.example.cruders.ui.screens.GameListScreen
import com.example.cruders.ui.screens.LoginScreen
import com.example.cruders.ui.screens.ProfileScreen
import com.example.cruders.ui.screens.RegisterScreen
import com.example.cruders.ui.screens.WelcomeScreen
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.cruders.datos.Datos
import com.example.cruders.ui.screens.GameDetailScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screens.Welcome.route) {

        // 1. Bienvenida
        composable(route = Screens.Welcome.route) {
            WelcomeScreen(
                onNavigate = {
                    navController.navigate(Screens.Login.route)
                }
            )
        }

        // 2. Login
        composable(route = Screens.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    // Si entra bien, va al catálogo y borramos el login del historial para que no regrese con el botón "Atrás"
                    navController.navigate(Screens.GameList.route) {
                        popUpTo(Screens.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screens.Register.route)
                }
            )
        }

        // 3. Registro
        composable(route = Screens.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    // Si se registra, lo mandamos al login
                    navController.popBackStack()
                },
                onNavigateToLogin = {
                    // Si ya tenía cuenta, solo retrocede al login
                    navController.popBackStack()
                }
            )
        }

        // 4. Catálogo
        composable(route = Screens.GameList.route) {
            GameListScreen(
                onNavigateToCart = { navController.navigate(Screens.Cart.route) },
                onNavigateToProfile = { navController.navigate(Screens.Profile.route) },
                onGameClick = { gameId ->
                    // Cuando tocan un juego, viajamos a la ruta de detalles enviando el ID
                    navController.navigate(Screens.GameDetail.createRoute(gameId))
                }
            )
        }

        // 5. Carrito
        composable(route = Screens.Cart.route) {
            CartScreen(
                onNavigateBack = { navController.popBackStack() } // Para regresar al catálogo
            )
        }
        // 6. Perfil
        composable(route = Screens.Profile.route) {
            ProfileScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogout = {
                    // Navegamos a la Bienvenida y limpiamos TODO el historial (backstack)
                    navController.navigate(Screens.Welcome.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        // 7. DETALLES DEL JUEGO
        composable(
            route = Screens.GameDetail.route,
            // Le decimos al navegador que espere recibir un número entero (Int) llamado "gameId"
            arguments = listOf(navArgument("gameId") { type = NavType.IntType })
        ) { backStackEntry ->
            // Extraemos el ID que nos enviaron
            val gameId = backStackEntry.arguments?.getInt("gameId") ?: 1
            // Buscamos en nuestros datos el juego que coincida con ese ID
            val game = Datos.gameList.find { it.id == gameId } ?: Datos.gameList.first()
            // Abrimos la pantalla enviándole el juego correcto
            GameDetailScreen(
                game = game,
                onNavigateBack = { navController.popBackStack() }
            )
        }

    }
}