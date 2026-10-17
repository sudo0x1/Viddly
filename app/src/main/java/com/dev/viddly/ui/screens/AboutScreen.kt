package com.dev.viddly.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.dev.viddly.R
import com.dev.viddly.components.SocialMediaButtons
import com.dev.viddly.components.FeatureItem
import com.dev.viddly.components.InformationItem

@Composable
fun AboutScreen(navHostController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        Image(
            painter = painterResource(R.drawable.ic_viddly_logo),
            contentDescription = "logo",
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth()
                .height(125.dp)
        )

        FlowRow(
            maxItemsInEachRow = 2,
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {

            InformationItem(
                painter = painterResource(id = R.drawable.ic_learning_user),
                title = stringResource(R.string.users_count),
                description = stringResource(R.string.users_count_description)
            )
            InformationItem(
                painter = painterResource(id = R.drawable.ic_followers),
                title = stringResource(R.string.daily_visits_count),
                description = stringResource(R.string.daily_visits_description)
            )
            InformationItem(
                painter = painterResource(id = R.drawable.ic_profile),
                title = stringResource(R.string.students_count),
                description = stringResource(R.string.students_count_description)
            )
            InformationItem(
                painter = painterResource(id = R.drawable.ic_courses),
                title = stringResource(R.string.courses_count),
                description = stringResource(R.string.courses_count_description)
            )

        }

        Text(
            text = stringResource(R.string.features),
            modifier = Modifier
                .padding(start = 18.dp, top = 30.dp, bottom = 8.dp)
                .align(Alignment.Start),
            style = TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )

        FlowRow(
            maxItemsInEachRow = 2,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            FeatureItem(
                painter = painterResource(id = R.drawable.ic_learning_user),
                description = stringResource(R.string.users_count_description)
            )
            FeatureItem(
                painter = painterResource(id = R.drawable.ic_followers),
                description = stringResource(R.string.daily_visits_description)
            )
            FeatureItem(
                painter = painterResource(id = R.drawable.ic_profile),
                description = stringResource(R.string.students_count_description)
            )
            FeatureItem(
                painter = painterResource(id = R.drawable.ic_courses),
                description = stringResource(R.string.courses_count_description)
            )

        }

        Text(
            text = stringResource(R.string.social_media_accounts),
            modifier = Modifier
                .padding(start = 18.dp, top = 30.dp, bottom = 8.dp)
                .align(Alignment.Start),
            style = TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )

        Spacer(modifier = Modifier.height(5.dp))
        SocialMediaButtons()
        Spacer(modifier = Modifier.height(10.dp))
    }
}
