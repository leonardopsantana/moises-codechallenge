package com.onepercentbetter.splash.presentation.navigation

import android.widget.Toast
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.onepercentbetter.navigation.routes.BottomNavRoutes
import com.onepercentbetter.navigation.routes.Routes
import com.onepercentbetter.splash.presentation.screens.SplashScreen

fun NavGraphBuilder.splashNavGraph(navController: NavHostController) {
    composable(Routes.SPLASH) {
        SplashScreen(
            onAnimationFinished = { navController.navigate(BottomNavRoutes.HOME) }
        )
    }
}