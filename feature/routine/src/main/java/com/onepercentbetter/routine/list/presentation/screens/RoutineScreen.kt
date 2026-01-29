package com.onepercentbetter.routine.list.presentation.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.onepercentbetter.core.ui.components.OPBTopBar
import com.onepercentbetter.core.ui.theme.ThemePreviews
import com.onepercentbetter.navigation.bottomnavigation.BottomNavItem
import com.onepercentbetter.navigation.bottomnavigation.OPBBottomNavigation
import org.koin.androidx.compose.koinViewModel

@Suppress("LongParameterList")
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoutineScreen(
    viewModel: RoutineViewModel = koinViewModel(),
    navController: NavController
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val scrollBehavior =
        TopAppBarDefaults.exitUntilCollapsedScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            OPBTopBar(
                title =  stringResource(BottomNavItem.Home.title),
                scrollBehavior = scrollBehavior,
            )
        },
        bottomBar = {
            OPBBottomNavigation(navController = navController)
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (val state = uiState) {
                is RoutineUIState.Success -> {
                }
                is RoutineUIState.Loading ->
                    CircularProgressIndicator(
                        modifier = Modifier.align(
                            Alignment.Center
                        )
                    )

                is RoutineUIState.Error -> Text("erro")
            }
        }
    }
}

@ThemePreviews
@Composable
fun RoutineScreenPreview() {
    RoutineScreen(navController = rememberNavController())
}
