package com.onepercentbetter.routine.data.model

data class GenreResponse(
    val id: Long,
    val name: String
)

data class GenresResponse(
    val genres: List<GenreResponse>
)