package com.onepercentbetter.goals.data.repository

import com.onepercentbetter.database.data.dao.GoalDao
import com.onepercentbetter.database.domain.model.GoalEntity
import com.onepercentbetter.goals.domain.model.Goal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface GoalRepository {
    fun getAllGoals(): Flow<List<Goal>>
    suspend fun addGoal(goal: Goal)
}

class GoalRepositoryImpl(
    private val goalDao: GoalDao
) : GoalRepository {
    override fun getAllGoals(): Flow<List<Goal>> {
        return goalDao.getAllGoals().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override suspend fun addGoal(goal: Goal) {
        goalDao.insertGoal(goal.toEntity())
    }
}

private fun GoalEntity.toDomainModel(): Goal {
    return Goal(
        id = id,
        description = description,
        categoryId = categoryId,
    )
}

private fun Goal.toEntity(): GoalEntity {
    return GoalEntity(
        id = id,
        description = description,
        categoryId = categoryId,
    )
}
