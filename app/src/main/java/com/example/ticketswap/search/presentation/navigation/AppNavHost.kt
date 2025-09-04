package com.example.ticketswap.search.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.ticketswap.search.presentation.screens.detail_screen.DetailScreen
import com.example.ticketswap.search.presentation.screens.search_screen.SearchScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "search_screen") {
        composable("search_screen") {
            SearchScreen(navController = navController)
        }
        composable(
            "detail_screen/{objectNumber}",
            arguments = listOf(navArgument("objectNumber") { type = NavType.StringType })
        ) { backStackEntry ->
            val objectNumber = backStackEntry.arguments?.getString("objectNumber")
            DetailScreen(navController = navController, objectNumber = objectNumber)
        }
    }
}