package com.onepercentbetter.routine.list.data.model

data class GenreResponse(
    val id: Long,
    val name: String
)

data class GenresResponse(
    val genres: List<GenreResponse>
)