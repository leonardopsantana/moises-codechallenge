package com.onepercentbetter.goals.domain.usecase

import com.onepercentbetter.goals.data.repository.GoalRepository
import com.onepercentbetter.goals.domain.model.Goal
import kotlinx.coroutines.flow.Flow

interface GetGoalsUseCase {
    operator fun invoke(): Flow<List<Goal>>
}

class GetGoalsUseCaseImpl(
    private val goalRepository: GoalRepository,
) : GetGoalsUseCase {
    override fun invoke(): Flow<List<Goal>> {
        return goalRepository.getAllGoals()
    }
}
