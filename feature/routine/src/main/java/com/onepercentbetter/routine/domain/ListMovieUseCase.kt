package com.onepercentbetter.routine.domain

import androidx.paging.PagingData
import com.onepercentbetter.routine.data.RoutineRepository
import com.onepercentbetter.routine.domain.model.Genre
import com.onepercentbetter.routine.domain.model.Stream
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

interface ListStreamUseCase {
    operator fun invoke(genre: Genre): Flow<PagingData<Stream>>
}

@Factory
class ListStreamUseCaseImpl(
    private val repository: RoutineRepository
) : ListStreamUseCase {
    override operator fun invoke(genre: Genre): Flow<PagingData<Stream>> {
        return repository.loadMovies(genre)
    }
}