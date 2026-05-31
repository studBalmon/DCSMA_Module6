package com.example.a2laureats.presentation.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a2laureats.presentation.auth.LoginScreen
import com.example.a2laureats.presentation.detail.LaureateDetailScreen
import com.example.a2laureats.presentation.favorites.FavoritesScreen
import com.example.a2laureats.presentation.list.NobelPrizesScreen

private object Routes {
    const val LOGIN = "login"
    const val LIST = "laureates_list"
    const val DETAIL = "laureate_detail/{year}/{category}/{laureateId}"
    const val FAVORITES = "favorites"

    fun detail(year: String, category: String, laureateId: Int) =
        "laureate_detail/$year/${Uri.encode(category)}/$laureateId"
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.LOGIN) {

        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.LIST) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.LIST) {
            NobelPrizesScreen(
                onLaureateClick = { year, category, laureateId ->
                    navController.navigate(Routes.detail(year, category, laureateId))
                },
                onFavoritesClick = { navController.navigate(Routes.FAVORITES) },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("year") { type = NavType.StringType },
                navArgument("category") { type = NavType.StringType },
                navArgument("laureateId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            LaureateDetailScreen(
                year = backStackEntry.arguments?.getString("year") ?: "",
                category = Uri.decode(backStackEntry.arguments?.getString("category") ?: ""),
                laureateId = backStackEntry.arguments?.getInt("laureateId") ?: 0,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.FAVORITES) {
            FavoritesScreen(
                onBack = { navController.popBackStack() },
                onLaureateClick = { year, category, laureateId ->
                    navController.navigate(Routes.detail(year, category, laureateId))
                },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
