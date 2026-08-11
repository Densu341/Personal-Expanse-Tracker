package com.example.expansetracker.presentation.dashboard

import com.example.expansetracker.domain.model.Transaction

data class DashboardState(
    val isLoading: Boolean = false,
    val totalBalance: Double = 0.0,
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val recentTransactions: List<Transaction> = emptyList(),
    val error: String? = null
)
