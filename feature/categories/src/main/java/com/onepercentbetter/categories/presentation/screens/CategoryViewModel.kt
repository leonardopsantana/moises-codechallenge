package com.onepercentbetter.categories.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.onepercentbetter.categories.domain.model.Category
import com.onepercentbetter.categories.domain.usecase.AddCategoryUseCase
import com.onepercentbetter.categories.domain.usecase.GetCategoriesUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CategoryViewModel(
    getCategoriesUseCase: GetCategoriesUseCase,
    private val addCategoryUseCase: AddCategoryUseCase,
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
}
