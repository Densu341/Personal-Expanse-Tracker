package com.example.expansetracker.data.repository

import com.example.expansetracker.data.local.dao.CategoryDao
import com.example.expansetracker.data.local.dao.TransactionDao
import com.example.expansetracker.data.mapper.toDomainModel
import com.example.expansetracker.data.mapper.toEntity
import com.example.expansetracker.domain.model.Transaction
import com.example.expansetracker.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TransactionRepositoryImpl(
    private val transactionDao: TransactionDao,
    private val categoryDao: CategoryDao
) : TransactionRepository {

    override fun getAllTransactions(): Flow<List<Transaction>> {
        return transactionDao.getAllTransactions().map { entities ->
            entities.map { entity ->
                val category = entity.categoryId?.let { categoryDao.getCategoryById(it)?.toDomainModel() }
                entity.toDomainModel(category)
            }
        }
    }

    override fun getTransactionsByDateRange(startDate: Long, endDate: Long): Flow<List<Transaction>> {
        return transactionDao.getTransactionsByDateRange(startDate, endDate).map { entities ->
            entities.map { entity ->
                val category = entity.categoryId?.let { categoryDao.getCategoryById(it)?.toDomainModel() }
                entity.toDomainModel(category)
            }
        }
    }

    override suspend fun getTransactionById(id: Int): Transaction? {
        val entity = transactionDao.getTransactionById(id) ?: return null
        val category = entity.categoryId?.let { categoryDao.getCategoryById(it)?.toDomainModel() }
        return entity.toDomainModel(category)
    }

    override suspend fun insertTransaction(transaction: Transaction) {
        transactionDao.insertTransaction(transaction.toEntity())
    }

    override suspend fun deleteTransaction(transaction: Transaction) {
        transactionDao.deleteTransaction(transaction.toEntity())
    }
}
