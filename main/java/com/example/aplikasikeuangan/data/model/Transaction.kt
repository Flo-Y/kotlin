package com.example.aplikasikeuangan.data.model

import java.util.Date

data class Transaction(
    val id: Int = 0,
    val isIncome: Boolean,          // true = pemasukan, false = pengeluaran
    val amount: Double,
    val description: String,
    val date: Date = Date(),
    val category: String = "Lainnya"
)