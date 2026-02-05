package com.onepercentbetter.routine.presentation.screens

sealed interface RoutineUIState {
    data object Loading : RoutineUIState
    data object Success : RoutineUIState
    data object Error : RoutineUIState
}