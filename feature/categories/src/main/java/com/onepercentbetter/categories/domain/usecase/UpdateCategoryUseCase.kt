package com.onepercentbetter.categories.domain.usecase

import com.onepercentbetter.categories.data.CategoryRepository
import com.onepercentbetter.categories.domain.model.Category

interface UpdateCategoryUseCase {
    suspend operator fun invoke(category: Category)
}

class UpdateCategoryUseCaseImpl(
    private val categoryRepository: CategoryRepository,
) : UpdateCategoryUseCase {
    override suspend fun invoke(category: Category) {
        categoryRepository.updateCategory(category)
    }
}