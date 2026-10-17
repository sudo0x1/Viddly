package com.dev.viddly.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.dev.viddly.ui.screens.AboutScreen
import com.dev.viddly.ui.screens.DocumentsScreen
import com.dev.viddly.ui.screens.HomeScreen
import com.dev.viddly.ui.screens.SplashScreen

@Composable
fun MainNavGraph(
    navHostController: NavHostController
){
    NavHost(navController = navHostController, startDestination = Routes.Splash.name){
        composable(Routes.Splash.name){
            SplashScreen(navHostController = navHostController)
        }
        composable(Routes.Home.name){
            HomeScreen()
        }
        composable(Routes.About.name){
            AboutScreen(navHostController)
        }
        composable(Routes.Documents.name){
            DocumentsScreen()
        }

    }
}