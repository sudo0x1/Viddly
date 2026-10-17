package com.dev.viddly

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@Composable
fun ChangeStatusBarColor(navHostController: NavHostController){

    val navBackStackEntry by navHostController.currentBackStackEntryAsState()
    val systemUiController  = rememberSystemUiController()
}