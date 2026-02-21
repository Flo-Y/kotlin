package com.example.aplikasikeuangan.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aplikasikeuangan.ui.screen.add.AddTransactionScreen
import com.example.aplikasikeuangan.ui.screen.home.HomeScreen
import com.example.aplikasikeuangan.ui.screen.login.LoginScreen
import com.example.aplikasikeuangan.viewmodel.MainViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: MainViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(
                viewModel = viewModel,  // kirim ViewModel ke LoginScreen
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onAddIncome = {
                    navController.navigate("add/income")
                },
                onAddExpense = {
                    navController.navigate("add/expense")
                },
                onLogout = {
                    viewModel.logout()
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }

        composable("add/{type}") { backStackEntry ->
            val type = backStackEntry.arguments?.getString("type") ?: "income"
            val isIncome = type == "income"

            AddTransactionScreen(
                viewModel = viewModel,
                isIncome = isIncome,
                onAdded = {
                    navController.popBackStack()
                }
            )
        }
    }
}