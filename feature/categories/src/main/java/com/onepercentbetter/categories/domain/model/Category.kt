package com.onepercentbetter.categories.domain.model

import com.onepercentbetter.database.domain.model.CategoryEntity

data class Category(
    val id: String,
    val name: String,
    val color: String,
)


internal fun CategoryEntity.toDomainModel(): Category {
    return Category(
        id = id,
        name = name,
        color = color,
    )
}

internal fun Category.toEntity(): CategoryEntity {
    return CategoryEntity(
        id = id,
        name = name,
        color = color,
    )
}