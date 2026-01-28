package com.onepercentbetter.categories.domain.usecase

import com.onepercentbetter.categories.data.CategoryRepository
import com.onepercentbetter.categories.domain.model.Category
import org.koin.core.annotation.Factory

interface AddCategoryUseCase {
    suspend operator fun invoke(category: Category)
}

class AddCategoryUseCaseImpl(
    private val categoryRepository: CategoryRepository,
) : AddCategoryUseCase {
    override suspend fun invoke(category: Category) {
        categoryRepository.insertCategory(category)
    }
}
