package com.example.expansetracker.data.mapper

import com.example.expansetracker.data.local.entity.TransactionEntity
import com.example.expansetracker.domain.model.Category
import com.example.expansetracker.domain.model.Transaction

fun TransactionEntity.toDomainModel(category: Category?): Transaction {
    return Transaction(
        id = id,
        title = title,
        amount = amount,
        type = type,
        category = category,
        timestamp = timestamp,
        note = note
    )
}

fun Transaction.toEntity(): TransactionEntity {
    return TransactionEntity(
        id = id,
        title = title,
        amount = amount,
        type = type,
        categoryId = category?.id,
        timestamp = timestamp,
        note = note
    )
}
