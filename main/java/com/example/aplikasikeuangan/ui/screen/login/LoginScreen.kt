package com.example.aplikasikeuangan.ui.screen.login

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.aplikasikeuangan.viewmodel.MainViewModel  // tambah import ini kalau belum
import androidx.compose.ui.platform.LocalContext  // untuk Toast kalau mau debug
import android.widget.Toast  // kalau mau debug

@Composable
fun LoginScreen(
    viewModel: MainViewModel,           // tambah parameter ini
    onLoginSuccess: () -> Unit          // callback kalau sukses
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Login ke Aplikasi Keuangan",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                // Panggil login di ViewModel
                viewModel.login(username, password)

                // Untuk test cepat: langsung sukses (nanti bisa tambah check password di sini kalau mau)
                // atau biarkan ViewModel handle state, lalu onLoginSuccess dipanggil otomatis via LaunchedEffect
                onLoginSuccess()

                // Optional debug: tampilkan Toast
                // Toast.makeText(LocalContext.current, "Login diklik! Password: $password", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }
    }
}