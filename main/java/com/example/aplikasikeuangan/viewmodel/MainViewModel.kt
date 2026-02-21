package com.example.aplikasikeuangan.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aplikasikeuangan.data.model.Transaction
import com.example.aplikasikeuangan.data.repository.FakeTransactionRepository
import com.example.aplikasikeuangan.data.repository.TransactionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: TransactionRepository = FakeTransactionRepository()
) : ViewModel() {

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions.asStateFlow()

    private val _balance = MutableStateFlow(0.0)
    val balance: StateFlow<Double> = _balance.asStateFlow()

    private val _monthlyIncome = MutableStateFlow(0.0)
    val monthlyIncome: StateFlow<Double> = _monthlyIncome.asStateFlow()

    private val _monthlyExpense = MutableStateFlow(0.0)
    val monthlyExpense: StateFlow<Double> = _monthlyExpense.asStateFlow()

    init {
        loadData()
    }

    fun login(username: String, password: String): Boolean {
        return if (username == "user" && password == "123") {
            _isLoggedIn.value = true
            true
        } else {
            false
        }
    }

    fun logout() {
        _isLoggedIn.value = false
    }

    fun loadData() {
        viewModelScope.launch {
            _transactions.value = repository.getAllTransactions()
            _balance.value = repository.getBalance()
            _monthlyIncome.value = repository.getMonthlyIncome()
            _monthlyExpense.value = repository.getMonthlyExpense()
        }
    }

    fun addTransaction(isIncome: Boolean, amount: Double, description: String, category: String) {
        viewModelScope.launch {
            val newTrans = Transaction(
                isIncome = isIncome,
                amount = amount,
                description = description,
                category = category
            )
            repository.addTransaction(newTrans)
            loadData() // refresh semua data
        }
    }
}