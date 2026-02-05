@file:OptIn(KoinExperimentalAPI::class)

package com.onepercentbetter.goals.presentation.navigation

import androidx.activity.compose.BackHandler
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.onepercentbetter.goals.di.GoalsModule
import com.onepercentbetter.goals.presentation.screens.GoalsScreen
import com.onepercentbetter.navigation.routes.BottomNavRoutes
import org.koin.compose.module.rememberKoinModules
import org.koin.core.annotation.KoinExperimentalAPI

fun NavGraphBuilder.goalsNavigation(navController: NavHostController) {
    composable(BottomNavRoutes.GOALS) {
        BackHandler(true) {}
        rememberKoinModules {
            listOf(GoalsModule.goalsModule)
        }
        GoalsScreen(navController = navController)
    }
}
