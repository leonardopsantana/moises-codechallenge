package com.onepercentbetter.splash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.onepercentbetter.core.ui.theme.OPBTheme
import com.onepercentbetter.navigation.NavigationGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OPBApp()
        }
    }
}

@Composable
fun OPBApp() {
    OPBTheme {
        val navController = rememberNavController()
        NavigationGraph(navController = navController)
    }
}
