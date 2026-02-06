package com.onepercentbetter.categories.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onepercentbetter.categories.domain.model.Category
import com.onepercentbetter.categories.domain.usecase.AddCategoryUseCase
import com.onepercentbetter.categories.domain.usecase.GetCategoriesUseCase
import com.onepercentbetter.categories.domain.usecase.UpdateCategoryUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CategoryViewModel(
    getCategoriesUseCase: GetCategoriesUseCase,
    private val addCategoryUseCase: AddCategoryUseCase,
    private val updateCategoryUseCase: UpdateCategoryUseCase,
) : ViewModel() {

    val uiState: StateFlow<CategoriesUIState> = getCategoriesUseCase()
        .map(CategoriesUIState::Success)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = CategoriesUIState.Loading,
        )

    fun onAddCategory(category: Category) {
        viewModelScope.launch {
            addCategoryUseCase(category)
        }
    }

    fun onUpdateCategory(category: Category) {
        viewModelScope.launch {
            updateCategoryUseCase(category)
        }
    }
}
