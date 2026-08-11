package com.example.expansetracker.domain.model

data class Transaction(
    val id: Int = 0,
    val title: String,
    val amount: Double,
    val type: TransactionType,
    val category: Category?,
    val timestamp: Long,
    val note: String? = null
)
