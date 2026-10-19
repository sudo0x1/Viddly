package com.dev.viddly.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.dev.viddly.data.courses
import com.dev.viddly.navigation.Routes

@Composable
fun CategoryContent(page: Int, navHostController: NavHostController) {

    val items = courses[page]
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(items) { courseItem ->
            CourseItemCard(courseItem) {
                navHostController.navigate(Routes.CourseDetail.name + "/$page/${courseItem.id}")
            }
        }
    }
}