@file:OptIn(KoinExperimentalAPI::class)

package com.onepercentbetter.categories.presentation.navigation

import androidx.activity.compose.BackHandler
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.onepercentbetter.categories.di.CategoryModule
import com.onepercentbetter.categories.presentation.screens.CategoriesScreen
import com.onepercentbetter.navigation.routes.BottomNavRoutes.CATEGORIES
import org.koin.compose.module.rememberKoinModules
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.ksp.generated.module

fun NavGraphBuilder.categoriesNavigation(navController: NavHostController) {
    composable(CATEGORIES) { nav ->
        BackHandler(true) {}
        rememberKoinModules {
            listOf(CategoryModule.categoriesModule)
        }
        CategoriesScreen(navController = navController)
    }
}
