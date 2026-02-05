@file:OptIn(KoinExperimentalAPI::class)

package com.onepercentbetter.routine.presentation.navigation

import androidx.activity.compose.BackHandler
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.onepercentbetter.navigation.routes.BottomNavRoutes.HOME_COMPLETE
import com.onepercentbetter.routine.di.ServiceModule
import com.onepercentbetter.routine.presentation.screens.RoutineScreen
import org.koin.compose.module.rememberKoinModules
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.ksp.generated.module

fun NavGraphBuilder.routineNavGraph(navController: NavHostController) {
    composable(HOME_COMPLETE) { nav ->
        BackHandler(true) {}
        rememberKoinModules {
            listOf(ServiceModule().module)
        }
        RoutineScreen(navController = navController)
    }
}


