package com.onepercentbetter.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.onepercentbetter.categories.presentation.navigation.categoriesNavigation
import com.onepercentbetter.goals.presentation.navigation.goalsNavigation
import com.onepercentbetter.routine.presentation.navigation.routineNavGraph
import com.onepercentbetter.splash.presentation.navigation.splashNavGraph
import com.onepercentbetter.navigation.routes.Routes
import com.onepercentbetter.routine.presentation.navigation.routineNavGraph

@Composable
fun NavigationGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.SPLASH) {
        splashNavGraph(navController = navController)
        routineNavGraph(navController = navController)
        goalsNavigation(navController = navController)
        categoriesNavigation(navController = navController)
    }
}


