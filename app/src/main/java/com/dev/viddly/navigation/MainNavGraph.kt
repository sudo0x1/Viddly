package com.dev.viddly.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.dev.viddly.ui.screens.AboutScreen
import com.dev.viddly.ui.screens.CourseDetail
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
            HomeScreen(navHostController)
        }
        composable(Routes.About.name){
            AboutScreen(navHostController)
        }
        composable(Routes.Documents.name){
            DocumentsScreen()
        }
        composable(
            route = "${Routes.CourseDetail.name}/{pageId}/{courseId}",
            arguments = listOf(
                navArgument("pageId") { type = NavType.StringType },
                navArgument("courseId") { type = NavType.StringType },
            ),
        ){ backStackEntry ->
            val pageId = backStackEntry.arguments?.getString("pageId")
            val courseId = backStackEntry.arguments?.getString("courseId")
            CourseDetail(
                pageId,
                courseId,
                navHostController
            )
        }

    }
}