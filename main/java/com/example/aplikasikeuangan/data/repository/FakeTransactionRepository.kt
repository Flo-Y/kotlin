package com.example.aplikasikeuangan.data.repository

import com.example.aplikasikeuangan.data.model.Transaction
import kotlinx.coroutines.delay
import java.util.Date
import java.util.concurrent.atomic.AtomicInteger

class FakeTransactionRepository : TransactionRepository {

    private val transactions = mutableListOf<Transaction>()
    private val idCounter = AtomicInteger(1)

    init {
        // Data dummy awal
        transactions.addAll(listOf(
            Transaction(1, true, 2500000.0, "Gaji Februari", Date(), "Gaji"),
            Transaction(2, false, 350000.0, "Bayar Kos", Date(), "Kebutuhan"),
            Transaction(3, true, 500000.0, "Freelance", Date(), "Lainnya"),
            Transaction(4, false, 120000.0, "Makan Siang", Date(), "Makanan")
        ))
    }

    override suspend fun getAllTransactions(): List<Transaction> {
        delay(300) // simulasi loading
        return transactions.sortedByDescending { it.date }
    }

    override suspend fun addTransaction(transaction: Transaction) {
        delay(200)
        val newTrans = transaction.copy(id = idCounter.getAndIncrement())
        transactions.add(newTrans)
    }

    override suspend fun getBalance(): Double {
        return transactions.sumOf { if (it.isIncome) it.amount else -it.amount }
    }

    override suspend fun getMonthlyIncome(): Double {
        return transactions
            .filter { it.isIncome && isCurrentMonth(it.date) }
            .sumOf { it.amount }
    }

    override suspend fun getMonthlyExpense(): Double {
        return transactions
            .filter { !it.isIncome && isCurrentMonth(it.date) }
            .sumOf { it.amount }
    }

    private fun isCurrentMonth(date: Date): Boolean {
        val now = Date()
        return date.month == now.month && date.year == now.year
    }
}