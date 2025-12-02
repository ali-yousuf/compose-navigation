package com.navigationdeep.app.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun DetailScreen(id: Int) {
    Text(
        text = "Detail Screen — ID = $id",
        modifier = Modifier.fillMaxSize()
    )
}
