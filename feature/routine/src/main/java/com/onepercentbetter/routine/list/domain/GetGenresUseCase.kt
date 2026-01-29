package com.onepercentbetter.routine.list.domain

import com.onepercentbetter.routine.list.data.ListStreamRepository
import com.onepercentbetter.routine.list.domain.model.Genre
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

interface GetGenresUseCase {
    suspend operator fun invoke(): Flow<List<Genre>>
}

@Factory
class GetGenresUseCaseImpl(
    private val repository: ListStreamRepository
) : GetGenresUseCase {
    override suspend fun invoke(): Flow<List<Genre>> {
        return repository.getGenres()
    }
}