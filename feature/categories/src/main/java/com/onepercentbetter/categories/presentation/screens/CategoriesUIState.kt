package com.onepercentbetter.categories.presentation.screens

import com.onepercentbetter.categories.domain.model.Category

sealed interface CategoriesUIState {
    data object Loading : CategoriesUIState
    data class Success(val categories: List<Category>) : CategoriesUIState
    data object Error : CategoriesUIState
}