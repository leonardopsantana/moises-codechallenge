package com.onepercentbetter.routine.domain

import com.onepercentbetter.routine.data.model.GenresResponse
import com.onepercentbetter.routine.data.model.ListStreamResponse
import com.onepercentbetter.routine.data.model.StreamResponse
import com.onepercentbetter.routine.domain.model.Genre
import com.onepercentbetter.routine.domain.model.ListStream
import com.onepercentbetter.routine.domain.model.Stream
import com.onepercentbetter.networking.Url

fun ListStreamResponse.toListStream(genre: String): ListStream =
    ListStream(
        categoryName = genre,
        streams = this.results.map { streamResponse ->
            streamResponse.toStream()
        }
    )

fun GenresResponse.toGenres(): List<Genre> = this.genres.map { genreResponse ->
    Genre(id = genreResponse.id, name = genreResponse.name)
}

fun StreamResponse.toStream(): Stream = Stream(
    description = overview,
    name = title,
    posterPathUrl = "${Url.IMAGE_URL_SIZE_300}${poster_path}",
    id = id
)