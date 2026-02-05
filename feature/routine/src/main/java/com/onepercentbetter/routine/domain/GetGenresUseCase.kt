package com.onepercentbetter.routine.domain

import com.onepercentbetter.routine.data.RoutineRepository
import com.onepercentbetter.routine.domain.model.Genre
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

interface GetGenresUseCase {
    suspend operator fun invoke(): Flow<List<Genre>>
}

@Factory
class GetGenresUseCaseImpl(
    private val repository: RoutineRepository
) : GetGenresUseCase {
    override suspend fun invoke(): Flow<List<Genre>> {
        return repository.getGenres()
    }
}