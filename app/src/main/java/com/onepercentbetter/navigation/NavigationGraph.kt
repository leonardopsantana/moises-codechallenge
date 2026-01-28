package com.onepercentbetter.navigation

import android.annotation.SuppressLint
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.onepercentbetter.categories.presentation.navigation.categoriesNavigation
import com.onepercentbetter.list_streams.list.presentation.navigation.listStreamsNavGraph
import com.onepercentbetter.splash.presentation.navigation.splashNavGraph
import com.onepercentbetter.navigation.bottomnavigation.OPBBottomNavigation
import com.onepercentbetter.navigation.routes.BottomNavRoutes
import com.onepercentbetter.navigation.routes.Routes

@Composable
fun NavigationGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.SPLASH) {
        splashNavGraph(navController = navController)
        listStreamsNavGraph(navController = navController)
        categoriesNavigation(navController = navController)
    }
}
