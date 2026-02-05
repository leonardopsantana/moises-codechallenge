package com.onepercentbetter.goals.domain.usecase

import com.onepercentbetter.goals.data.repository.GoalRepository
import com.onepercentbetter.goals.domain.model.Goal
import org.koin.core.annotation.Factory

interface AddGoalUseCase {
    suspend operator fun invoke(goal: Goal)
}

class AddGoalUseCaseImpl(
    private val goalRepository: GoalRepository,
) : AddGoalUseCase {
    override suspend fun invoke(goal: Goal) {
        goalRepository.addGoal(goal)
    }
}
