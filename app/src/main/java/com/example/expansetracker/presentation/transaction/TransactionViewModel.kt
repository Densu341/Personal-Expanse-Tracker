package com.example.expansetracker.presentation.transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expansetracker.domain.model.Category
import com.example.expansetracker.domain.model.Transaction
import com.example.expansetracker.domain.model.TransactionType
import com.example.expansetracker.domain.usecase.AddTransactionUseCase
import com.example.expansetracker.domain.usecase.GetTransactionsUseCase
import com.example.expansetracker.domain.usecase.ManageCategoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val addTransactionUseCase: AddTransactionUseCase,
    private val getTransactionsUseCase: GetTransactionsUseCase,
    private val manageCategoryUseCase: ManageCategoryUseCase
) : ViewModel() {

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions.asStateFlow()

    init {
        loadCategories()
        loadTransactions()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            manageCategoryUseCase.getAllCategories().collect {
                _categories.value = it
            }
        }
    }

    private fun loadTransactions() {
        viewModelScope.launch {
            getTransactionsUseCase().collect {
                _transactions.value = it
            }
        }
    }

    fun addTransaction(
        title: String,
        amount: Double,
        type: TransactionType,
        category: Category?,
        note: String?
    ) {
        viewModelScope.launch {
            val transaction = Transaction(
                title = title,
                amount = amount,
                type = type,
                category = category,
                timestamp = System.currentTimeMillis(),
                note = note
            )
            addTransactionUseCase(transaction)
        }
    }
}
