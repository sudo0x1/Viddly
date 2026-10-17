package com.dev.viddly.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dev.viddly.R


@Composable
fun CertificatItem(){
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                    Brush.linearGradient(
                        listOf(
                            Color(0xff50ABFF),
                            Color(0xff000080),
                        )
                    )
                ),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.ic_viddly_logo),
                contentDescription = "",
                modifier = Modifier
                    .padding(top = 30.dp, bottom = 30.dp, start = 20.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .size(150.dp, 90.dp),
                contentScale = ContentScale.FillBounds
            )

            Text(
                modifier = Modifier.padding(end = 8.dp, start = 8.dp),
                text = "Test 1",
                color = Color.White,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }

        Image(
            painter = painterResource(id = R.drawable.ic_completed),
            contentDescription = "",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.offset(y = (-8).dp)
                .rotate(-5f).size(80.dp, 100.dp).align(Alignment.TopStart)
        )

    }
}