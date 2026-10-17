package com.dev.viddly.navigation

sealed class Routes (val name:String){
    data object Home:Routes("home")
    data object Splash:Routes("splash")
    data object EnterPhone:Routes("EnterPhone")
    data object VerifyPhone:Routes("VerifyPhone")
    data object Documents:Routes("Documents")
    data object About:Routes("About")
    data object CourseDetail:Routes("CourseDetail")
    data object Player:Routes("Player")
}