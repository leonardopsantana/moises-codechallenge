package com.onepercentbetter.routine.data

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.onepercentbetter.networking.handleError.toFlow
import com.onepercentbetter.routine.domain.toGenres
import com.onepercentbetter.routine.domain.toStream
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.koin.core.annotation.Factory

interface RoutineRepository {
    suspend fun getGenres(): Flow<List<com.onepercentbetter.routine.domain.model.Genre>>

    suspend fun topRatedStream(): Flow<com.onepercentbetter.routine.domain.model.Stream>

    fun loadMovies(genre: com.onepercentbetter.routine.domain.model.Genre): Flow<PagingData<com.onepercentbetter.routine.domain.model.Stream>>
}

@Factory
class RoutineRepositoryImpl(
    private val service: RoutineService,
) : RoutineRepository {

    override suspend fun getGenres(): Flow<List<com.onepercentbetter.routine.domain.model.Genre>> {
        return service.getGenres().toFlow().map { it.toGenres() }
    }

    override suspend fun topRatedStream() = service.getTopRatedMovies().toFlow().map {
        it.results.first { it.poster_path != null }.toStream()
    }

    override fun loadMovies(genre: com.onepercentbetter.routine.domain.model.Genre): Flow<PagingData<com.onepercentbetter.routine.domain.model.Stream>> {
        return Pager(
            config = PagingConfig(
                pageSize = PAGE_SIZE,
                maxSize = MAX_SIZE,
            ),
            pagingSourceFactory = {
                RoutineDataSource(
                    service,
                    genreName = genre.name,
                    genreId = genre.id
                )
            },
            initialKey = 1
        ).flow
    }

    companion object {
        private const val PAGE_SIZE = 20
        private const val MAX_SIZE = 500
    }
}