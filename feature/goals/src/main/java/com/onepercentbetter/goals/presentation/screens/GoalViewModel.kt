package com.onepercentbetter.goals.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onepercentbetter.goals.domain.model.Goal
import com.onepercentbetter.goals.domain.usecase.AddGoalUseCase
import com.onepercentbetter.goals.domain.usecase.GetGoalsUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface GoalsUIState {
    data class Success(val goals: List<Goal>) : GoalsUIState
    data object Loading : GoalsUIState
    data object Error : GoalsUIState
}

class GoalViewModel(
    getGoalsUseCase: GetGoalsUseCase,
    private val addGoalUseCase: AddGoalUseCase,
) : ViewModel() {

    val uiState: StateFlow<GoalsUIState> = getGoalsUseCase()
        .map(GoalsUIState::Success)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = GoalsUIState.Loading,
        )

    fun onAddGoal(goal: Goal) {
        viewModelScope.launch {
            addGoalUseCase(goal)
        }
    }
}
