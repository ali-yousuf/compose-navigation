package com.navigationdeep.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.navigationdeep.app.navigation.RootNavGraph
import com.navigationdeep.app.ui.theme.AndroidcomposenavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidcomposenavigationTheme {
                RootNavGraph()
            }
        }
    }
}
