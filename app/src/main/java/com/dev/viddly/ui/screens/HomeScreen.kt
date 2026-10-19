package com.dev.viddly.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.navigation.NavHostController
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.dev.viddly.R
import com.dev.viddly.components.CategoryContent
import com.dev.viddly.components.CategoryItem
import kotlinx.coroutines.launch


data class CoursesCategory(
    val title:String,
    val icon: Painter,
)
@Composable
fun HomeScreen(navHostController: NavHostController){


    val tabItems = listOf(
        CoursesCategory(
            title = stringResource(R.string.website_design),
            icon = painterResource(id = R.drawable.ic_web_design)
        ),

        CoursesCategory(
            title = stringResource(R.string.mobile_app_development),
            icon = painterResource(id = R.drawable.ic_mobile)
        ),

        CoursesCategory(
            title = stringResource(R.string.artificial_intelligence),
            icon = painterResource(id = R.drawable.ic_artificial_intelligence)
        ),
        CoursesCategory(
            title = stringResource(R.string.game_development),
            icon = painterResource(id = R.drawable.ic_game_development)
        ),
    )

    val pagerState = rememberPagerState(pageCount = { tabItems.size })
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        ScrollableTabRow(
            containerColor = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 15.dp, top = 5.dp),
            indicator = {},
            divider = {},
            selectedTabIndex = pagerState.currentPage
        ) {

            tabItems.forEachIndexed { index, category ->
                CategoryItem(
                    selected = pagerState.currentPage == index,
                    item = category,
                ){
                    scope.launch { pagerState.animateScrollToPage(index) }
                }
            }
        }
        HorizontalPager(
            modifier = Modifier.fillMaxSize(),
            state = pagerState
        ) { page ->
            CategoryContent(page,navHostController)
        }

    }
}