package com.example.aplikasikeuangan.ui.screen.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.aplikasikeuangan.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onAddIncome: () -> Unit,
    onAddExpense: () -> Unit,
    onLogout: () -> Unit
) {
    val balance by viewModel.balance.collectAsState(initial = 0.0)
    val monthlyIncome by viewModel.monthlyIncome.collectAsState(initial = 0.0)
    val monthlyExpense by viewModel.monthlyExpense.collectAsState(initial = 0.0)
    val transactions by viewModel.transactions.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Manajemen Keuangan") },
                actions = {
                    TextButton(onClick = onLogout) {
                        Text("Logout")
                    }
                }
            )
        },
        floatingActionButton = {
            Column {
                FloatingActionButton(onClick = onAddIncome) {
                    Icon(Icons.Filled.Add, contentDescription = "Tambah Pemasukan")
                }
                Spacer(modifier = Modifier.height(16.dp))
                FloatingActionButton(
                    onClick = onAddExpense,
                    containerColor = Color.Red
                ) {
                    Icon(Icons.Filled.Remove, contentDescription = "Tambah Pengeluaran")
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Total Saldo", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "Rp ${"%,.0f".format(balance)}",
                        style = MaterialTheme.typography.headlineLarge,
                        color = if (balance >= 0) Color.Green else Color.Red
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Card {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Pemasukan Bulan Ini")
                        Text(
                            "Rp ${"%,.0f".format(monthlyIncome)}",
                            color = Color.Green
                        )
                    }
                }
                Card {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Pengeluaran Bulan Ini")
                        Text(
                            "Rp ${"%,.0f".format(monthlyExpense)}",
                            color = Color.Red
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Riwayat Transaksi", style = MaterialTheme.typography.titleLarge)

            LazyColumn {
                items(transactions) { trans ->
                    ListItem(
                        headlineContent = { Text(trans.description) },
                        supportingContent = { Text(if (trans.isIncome) "Pemasukan" else "Pengeluaran") },
                        trailingContent = {
                            Text(
                                text = if (trans.isIncome) "+Rp ${"%,.0f".format(trans.amount)}" else "-Rp ${"%,.0f".format(trans.amount)}",
                                color = if (trans.isIncome) Color.Green else Color.Red
                            )
                        }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}