package com.example.spaceapps.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spaceapps.ui.detail.DetailScreen
import com.example.spaceapps.ui.login.LoginScreen
import com.example.spaceapps.ui.rockets.RocketsScreen
import com.example.spaceapps.ui.splash.SplashScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "splash") {

        composable("splash") {
            SplashScreen(navController)
        }

        composable("login") {
            LoginScreen(navController)
        }

        composable("rockets") {
            RocketsScreen(navController)
        }

        composable("detail/{id}") {
            DetailScreen(it.arguments?.getString("id") ?: "")
        }
    }
}
