package com.dev.viddly.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dev.viddly.ui.screens.CoursesCategory
import com.dev.viddly.ui.theme.endLinearGradient
import com.dev.viddly.ui.theme.startLinearGradient

@Composable
fun CategoryItem(
    selected: Boolean,
    item: CoursesCategory,
    onClick: () -> Unit
) {
    val tint = if (selected) endLinearGradient
    else Color.Transparent

    Card (
        colors =  CardDefaults.cardColors(containerColor = tint),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .padding(horizontal = 4.dp)
            .clip(RoundedCornerShape(12.dp),)
            .height(40.dp),
        border = BorderStroke(1.dp, startLinearGradient.copy(0.7f)),
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = item.icon,
                contentDescription = "",
                modifier = Modifier
                    .padding(end = 4.dp)
                    .size(30.dp)
            )
            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (selected) Color.White else startLinearGradient
            )
        }
    }
}