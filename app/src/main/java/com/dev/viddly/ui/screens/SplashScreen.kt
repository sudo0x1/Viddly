package com.dev.viddly.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.dev.viddly.R
import com.dev.viddly.components.BottomSheetNoInternet
import com.dev.viddly.navigation.Routes
import com.dev.viddly.utils.isOnline
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(navHostController: NavHostController) {

    val context = LocalContext.current

    var showNoIntDialog by remember {
        mutableStateOf(false)
    }

    var showRetryButton by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(key1 = true) {
        if(!context.isOnline()){
            showRetryButton = true
            showNoIntDialog = true
        }else{
            // navigate to home
            delay(1000.milliseconds)
            navHostController.navigate(Routes.Home.name) {
                popUpTo(Routes.Splash.name) {
                    inclusive = true
                    saveState = true
                }
                restoreState = true
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xff50ABFF),
                        Color(0xff000080),
                    )
                )
            )
    ) {

        Image(
            modifier = Modifier
                .size(140.dp, 111.dp)
                .align(Alignment.Center),
            painter = painterResource(id = R.drawable.logo),
            contentDescription = ""
        )

        if(showRetryButton){
            OutlinedButton(
                modifier = Modifier
                    .padding(bottom = 30.dp)
                    .fillMaxWidth(0.8f)
                    .height(50.dp)
                    .align(Alignment.BottomCenter),
                border = BorderStroke(1.dp, Color.White),
//                shape = RoundedCornerShape(11.dp),
                onClick = {
                    if(context.isOnline()){
                        navHostController.navigate(Routes.Home.name) {
                            popUpTo(Routes.Splash.name) {
                                inclusive = true
                                saveState = true
                            }
                            restoreState = true
                        }
                    }else{
                        showRetryButton = true
                        showNoIntDialog = true
                    }
                }
            ) {
                Text(
                    text = stringResource(R.string.try_again_please),
                    color = Color.White,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
    // bottom sheet for no internet
    BottomSheetNoInternet(showNoIntDialog) {
        showNoIntDialog = false
    }
}