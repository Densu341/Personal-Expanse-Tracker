package com.example.expansetracker.di

import com.example.expansetracker.data.local.dao.CategoryDao
import com.example.expansetracker.data.local.dao.TransactionDao
import com.example.expansetracker.data.repository.CategoryRepositoryImpl
import com.example.expansetracker.data.repository.TransactionRepositoryImpl
import com.example.expansetracker.domain.repository.CategoryRepository
import com.example.expansetracker.domain.repository.TransactionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideCategoryRepository(categoryDao: CategoryDao): CategoryRepository {
        return CategoryRepositoryImpl(categoryDao)
    }

    @Provides
    @Singleton
    fun provideTransactionRepository(
        transactionDao: TransactionDao,
        categoryDao: CategoryDao
    ): TransactionRepository {
        return TransactionRepositoryImpl(transactionDao, categoryDao)
    }
}
