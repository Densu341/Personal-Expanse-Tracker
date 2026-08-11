package com.example.expansetracker.domain.model

data class Category(
    val id: Int = 0,
    val name: String,
    val type: TransactionType,
    val iconName: String,
    val colorHex: String,
    val isDefault: Boolean = false
)
