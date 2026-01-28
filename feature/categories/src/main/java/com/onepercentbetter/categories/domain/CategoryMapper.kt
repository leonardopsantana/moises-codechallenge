package com.onepercentbetter.categories.domain

import com.onepercentbetter.categories.domain.model.Category
import com.onepercentbetter.database.domain.model.CategoryEntity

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