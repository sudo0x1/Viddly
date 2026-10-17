package com.dev.viddly.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.dev.viddly.components.CertificatItem

@Composable
fun DocumentsScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(top = 8.dp)
    ) {
        item { Spacer(modifier = Modifier.height(8.dp)) }
        item {  CertificatItem() }
        item {  CertificatItem() }
        item {  CertificatItem() }
        item {  CertificatItem() }
    }
}