package com.example.expansetracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.expansetracker.data.local.dao.CategoryDao
import com.example.expansetracker.data.local.dao.TransactionDao
import com.example.expansetracker.data.local.entity.CategoryEntity
import com.example.expansetracker.data.local.entity.TransactionEntity

@Database(
    entities = [CategoryEntity::class, TransactionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract val categoryDao: CategoryDao
    abstract val transactionDao: TransactionDao
}
