package com.example.expansetracker.domain.usecase

import com.example.expansetracker.domain.model.Transaction
import com.example.expansetracker.domain.repository.TransactionRepository
import javax.inject.Inject

class AddTransactionUseCase @Inject constructor(
    private val transactionRepository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction) {
        if (transaction.amount <= 0) {
            throw IllegalArgumentException("Amount must be greater than zero")
        }
        transactionRepository.insertTransaction(transaction)
    }
}
