package com.example.practica1moviles22101780

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practica1moviles22101780.ui.theme.WaterCalculatorScreen
import com.example.practica1moviles22101780.ui.theme.ActivityLogScreen
import com.example.practica1moviles22101780.ui.theme.CarCatalogScreen
import com.example.practica1moviles22101780.ui.theme.MainMenuScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "mainMenu") {
        composable("mainMenu") { MainMenuScreen(navController) }
        composable("waterCalculator") { WaterCalculatorScreen(navController) }
        composable("activityLog") { ActivityLogScreen(navController) }
        composable("carCatalog") { CarCatalogScreen(navController) }
    }
}