package com.navigationdeep.app.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HomeScreen(onNavigateToList: () -> Unit) {
    Button(
        onClick = onNavigateToList,
        modifier = Modifier.fillMaxSize()
    ) {
        Text("Go to List")
    }
}
