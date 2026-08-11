package com.example.expansetracker.domain.usecase

import com.example.expansetracker.domain.model.Category
import com.example.expansetracker.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ManageCategoryUseCase @Inject constructor(
    private val categoryRepository: CategoryRepository
) {
    fun getAllCategories(): Flow<List<Category>> {
        return categoryRepository.getAllCategories()
    }

    suspend fun addCategory(category: Category) {
        if (category.name.isBlank()) {
            throw IllegalArgumentException("Category name cannot be blank")
        }
        categoryRepository.insertCategory(category)
    }

    suspend fun deleteCategory(category: Category) {
        if (category.isDefault) {
            throw IllegalArgumentException("Cannot delete default category")
        }
        categoryRepository.deleteCategory(category)
    }
}
