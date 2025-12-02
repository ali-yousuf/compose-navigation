package com.navigationdeep.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ListScreen(onNavigateToDetail: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        (1..5).forEach { id ->
            Button(
                onClick = { onNavigateToDetail(id) },
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            ) {
                Text("Open Detail $id")
            }
        }
    }
}
