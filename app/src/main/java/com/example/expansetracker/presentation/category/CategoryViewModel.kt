package com.example.expansetracker.presentation.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expansetracker.domain.model.Category
import com.example.expansetracker.domain.model.TransactionType
import com.example.expansetracker.domain.usecase.ManageCategoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val manageCategoryUseCase: ManageCategoryUseCase
) : ViewModel() {

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            manageCategoryUseCase.getAllCategories().collect {
                _categories.value = it
            }
        }
    }

    fun addCategory(name: String, type: TransactionType, iconName: String, colorHex: String) {
        viewModelScope.launch {
            val category = Category(
                name = name,
                type = type,
                iconName = iconName,
                colorHex = colorHex
            )
            manageCategoryUseCase.addCategory(category)
        }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch {
            manageCategoryUseCase.deleteCategory(category)
        }
    }
}
