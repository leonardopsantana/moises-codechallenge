@file:OptIn(KoinExperimentalAPI::class)

package com.onepercentbetter.routine.list.presentation.navigation

import androidx.activity.compose.BackHandler
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.onepercentbetter.routine.list.presentation.screens.RoutineScreen
import com.onepercentbetter.routine.list.di.ListStreamModule
import com.onepercentbetter.navigation.routes.BottomNavRoutes.HOME_COMPLETE
import org.koin.compose.module.rememberKoinModules
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.ksp.generated.module

internal const val DEFAULT_ID = ""

fun NavGraphBuilder.routineNavGraph(navController: NavHostController) {
    composable(HOME_COMPLETE) { nav ->
        BackHandler(true) {}
        rememberKoinModules {
            listOf(ListStreamModule().module)
        }
        RoutineScreen(navController = navController)
    }
}


