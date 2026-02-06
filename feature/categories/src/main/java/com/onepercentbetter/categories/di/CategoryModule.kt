package com.onepercentbetter.categories.di

import com.onepercentbetter.categories.data.CategoryRepository
import com.onepercentbetter.categories.data.CategoryRepositoryImpl
import com.onepercentbetter.categories.domain.usecase.AddCategoryUseCase
import com.onepercentbetter.categories.domain.usecase.AddCategoryUseCaseImpl
import com.onepercentbetter.categories.domain.usecase.GetCategoriesUseCase
import com.onepercentbetter.categories.domain.usecase.GetCategoriesUseCaseImpl
import com.onepercentbetter.categories.domain.usecase.UpdateCategoryUseCase
import com.onepercentbetter.categories.domain.usecase.UpdateCategoryUseCaseImpl
import com.onepercentbetter.categories.presentation.screens.CategoryViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.dsl.module

@Module
@ComponentScan("com.onepercentbetter.categories")
object CategoryModule {
    val categoriesModule = module {
        factory<CategoryRepository> { CategoryRepositoryImpl(get()) }
        factory<GetCategoriesUseCase> { GetCategoriesUseCaseImpl(get()) }
        factory<AddCategoryUseCase> { AddCategoryUseCaseImpl(get()) }
        factory<UpdateCategoryUseCase> { UpdateCategoryUseCaseImpl(get()) }
        viewModel { CategoryViewModel(get(), get(), get()) }
    }
}
