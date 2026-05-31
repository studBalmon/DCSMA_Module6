package com.example.a3autorizacion.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.a3autorizacion.di.AppContainer
import com.example.a3autorizacion.presentation.login.LoginScreen
import com.example.a3autorizacion.presentation.login.LoginViewModel
import com.example.a3autorizacion.presentation.userdetail.UserDetailScreen
import com.example.a3autorizacion.presentation.userdetail.UserDetailViewModel
import com.example.a3autorizacion.presentation.users.UsersListScreen
import com.example.a3autorizacion.presentation.users.UsersListViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    startDestination: String,
    container: AppContainer
) {
    NavHost(navController = navController, startDestination = startDestination) {

        composable("login") {
            val vm: LoginViewModel = viewModel(
                factory = LoginViewModel.factory(container.loginUseCase)
            )
            LoginScreen(
                viewModel = vm,
                onLoginSuccess = {
                    navController.navigate("users") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("users") {
            val vm: UsersListViewModel = viewModel(
                factory = UsersListViewModel.factory(container.getUsersUseCase)
            )
            UsersListScreen(
                viewModel = vm,
                onUserClick = { userId -> navController.navigate("user_detail/$userId") }
            )
        }

        composable(
            route = "user_detail/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.IntType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getInt("userId") ?: return@composable
            val vm: UserDetailViewModel = viewModel(
                factory = UserDetailViewModel.factory(
                    container.getUserDetailUseCase,
                    container.logoutUseCase,
                    userId
                )
            )
            UserDetailScreen(
                viewModel = vm,
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
