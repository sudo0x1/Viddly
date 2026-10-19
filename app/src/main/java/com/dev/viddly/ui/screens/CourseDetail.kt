package com.dev.viddly.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

@Composable
fun CourseDetail(cpageId:String?,courseId: String?, navHostController: NavHostController) {

    Text(text = courseId.toString())

}