package com.dev.viddly.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import com.dev.viddly.navigation.BottomNavigationItem
import com.dev.viddly.navigation.Routes
import com.dev.viddly.ui.theme.startLinearGradient

@Composable
fun MyBottomNavigation(
    navHostController: NavHostController,
    items: List<BottomNavigationItem>,
    backStackEntry: State<NavBackStackEntry?>,
){
    Column() {
        HorizontalDivider(
            thickness = 1.dp,
            color = Color.LightGray.copy(0.6f)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .padding(horizontal = 12.dp)
                .background(Color.White),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { navItem ->
                val selected = navItem.route == backStackEntry.value?.destination?.route
                val tint = if (selected) startLinearGradient else Color.DarkGray
                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        navHostController.navigateSingleTopTo(navItem.route)
                    },
                    icon = {
                        Icon(
                            painter = if(selected){
                                navItem.selectedIcon
                            } else{
                                navItem.unSelectedIcon
                            },
                            contentDescription = "",
                            tint = tint,
                            modifier = Modifier.size(25.dp)
                        )
                    },
                    modifier = Modifier,
                    enabled = true,
                    label = {
                        Text(
                            text = navItem.name,
                            color = tint,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    colors =  NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent
                    ),
                )
            }
        }
    }
}

fun NavHostController.navigateSingleTopTo(route: String) =
    this.navigate(route) {
        popUpTo(Routes.Home.name) {
            saveState = true
            inclusive = false
        }
        launchSingleTop = true
        restoreState = true
    }