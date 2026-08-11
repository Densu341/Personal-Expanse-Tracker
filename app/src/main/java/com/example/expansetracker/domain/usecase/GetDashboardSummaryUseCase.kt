package com.example.expansetracker.domain.usecase

import com.example.expansetracker.domain.model.Transaction
import com.example.expansetracker.domain.model.TransactionType
import com.example.expansetracker.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetDashboardSummaryUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    fun invoke(): Flow<DashboardSummary> {
        return transactionRepository.getAllTransactions().map { transactions ->
            val totalIncome = transactions.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
            val totalExpense = transactions.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
            val totalBalance = totalIncome - totalExpense
            val recentTransactions = transactions.sortedByDescending { it.timestamp }.take(5)

            DashboardSummary(
                totalBalance = totalBalance,
                totalIncome = totalIncome,
                totalExpense = totalExpense,
                recentTransactions = recentTransactions
            )
        }
    }
}

data class DashboardSummary(
    val totalBalance: Double,
    val totalIncome: Double,
    val totalExpense: Double,
    val recentTransactions: List<Transaction>
)
