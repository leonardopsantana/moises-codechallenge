package com.onepercentbetter.list_streams.list.domain

import com.onepercentbetter.list_streams.list.data.model.GenresResponse
import com.onepercentbetter.list_streams.list.data.model.ListStreamResponse
import com.onepercentbetter.list_streams.list.data.model.StreamResponse
import com.onepercentbetter.list_streams.list.domain.model.Genre
import com.onepercentbetter.list_streams.list.domain.model.ListStream
import com.onepercentbetter.list_streams.list.domain.model.Stream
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