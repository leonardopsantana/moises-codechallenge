package com.onepercentbetter.categories.domain.usecase

import com.onepercentbetter.categories.data.CategoryRepository
import com.onepercentbetter.categories.domain.model.Category
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

interface GetCategoriesUseCase {
    operator fun invoke(): Flow<List<Category>>
}

class GetCategoriesUseCaseImpl(
    private val categoryRepository: CategoryRepository,
) : GetCategoriesUseCase {
    override fun invoke(): Flow<List<Category>> {
        return categoryRepository.getAllCategories()
    }
}
