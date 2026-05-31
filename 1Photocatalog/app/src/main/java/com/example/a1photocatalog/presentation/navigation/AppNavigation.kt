package com.example.a1photocatalog.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a1photocatalog.presentation.detail.PhotoDetailScreen
import com.example.a1photocatalog.presentation.list.PhotoListScreen

private const val ROUTE_LIST = "list"
private const val ROUTE_DETAIL = "detail/{photoId}"

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ROUTE_LIST) {
        composable(ROUTE_LIST) {
            PhotoListScreen(
                onPhotoClick = { photo ->
                    navController.navigate("detail/${photo.id}")
                }
            )
        }
        composable(
            route = ROUTE_DETAIL,
            arguments = listOf(navArgument("photoId") { type = NavType.StringType })
        ) {
            PhotoDetailScreen(onBack = navController::popBackStack)
        }
    }
}
