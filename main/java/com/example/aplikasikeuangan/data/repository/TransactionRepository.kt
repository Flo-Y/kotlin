package com.example.aplikasikeuangan.data.repository

import com.example.aplikasikeuangan.data.model.Transaction
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    suspend fun getAllTransactions(): List<Transaction>
    suspend fun addTransaction(transaction: Transaction)
    suspend fun getBalance(): Double
    suspend fun getMonthlyIncome(): Double
    suspend fun getMonthlyExpense(): Double
}