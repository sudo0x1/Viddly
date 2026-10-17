package com.dev.viddly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.dev.viddly.components.MyBottomNavigation
import com.dev.viddly.navigation.MainNavGraph
import com.dev.viddly.components.MyTopBar
import com.dev.viddly.navigation.BottomNavigationItem
import com.dev.viddly.navigation.Routes
import com.dev.viddly.ui.theme.ViddlyTheme

class MainActivity : ComponentActivity() {

    private lateinit var navHostController: NavHostController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            navHostController = rememberNavController()

            ViddlyTheme {


                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {

                    val items = listOf(
                        BottomNavigationItem(
                            route = Routes.Home.name,
                            name = stringResource(R.string.home),
                            selectedIcon = painterResource(id = R.drawable.ic_home),
                            unSelectedIcon = painterResource(id = R.drawable.ic_home_outlined)
                        ),
                        BottomNavigationItem(
                            route = Routes.About.name,
                            name = stringResource(R.string.about_us),
                            selectedIcon = painterResource(id = R.drawable.ic_about_us),
                            unSelectedIcon = painterResource(id = R.drawable.ic_about_us_outlined)
                        ),
                        BottomNavigationItem(
                            route = Routes.Documents.name,
                            name = stringResource(R.string.documents),
                            selectedIcon = painterResource(id = R.drawable.ic_doc),
                            unSelectedIcon = painterResource(id = R.drawable.ic_doc_outlined)
                        ),
                    )


                    val backStackEntry = navHostController.currentBackStackEntryAsState()
                    val show = backStackEntry.value?.destination?.route in items.map { it.route }

                    Scaffold(
                        modifier = Modifier.fillMaxSize().systemBarsPadding(),
                        containerColor = Color.White,
                        topBar = {
                            AnimatedVisibility(
                                visible = show,
                                enter = fadeIn() + expandVertically(animationSpec = tween(1000)),
                                exit = fadeOut() + shrinkVertically(animationSpec = tween(1000))
                            ) {
                                MyTopBar()
                            }
                        },
                        bottomBar = {
                            AnimatedVisibility(
                                visible = show,
                                enter = fadeIn() + expandVertically(animationSpec = tween(1000)),
                                exit = fadeOut() + shrinkVertically(animationSpec = tween(1000))
                            ) {
                                MyBottomNavigation(
                                    navHostController, items,backStackEntry
                                )
                            }
                        },
                    ) { innerPadding ->
                        Column(
                            modifier = Modifier.fillMaxSize().padding(innerPadding).background(Color.White)
                        ) {
                            MainNavGraph(navHostController)
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ViddlyTheme {
    }
}