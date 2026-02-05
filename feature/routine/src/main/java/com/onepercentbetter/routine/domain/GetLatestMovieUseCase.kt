package com.onepercentbetter.routine.domain

import com.onepercentbetter.routine.data.RoutineRepository
import com.onepercentbetter.routine.domain.model.Stream
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

interface GetTopRatedStream {
    suspend operator fun invoke(): Flow<Stream>
}

@Factory
class GetTopRatedStreamImpl(
    private val repository: RoutineRepository
) : GetTopRatedStream {
    override suspend operator fun invoke(): Flow<Stream> {
        return repository.topRatedStream()
    }
}