package com.onepercentbetter.routine.list.presentation.screens

sealed interface RoutineUIState {
    data object Loading : RoutineUIState
    data object Success : RoutineUIState
    data object Error : RoutineUIState
}