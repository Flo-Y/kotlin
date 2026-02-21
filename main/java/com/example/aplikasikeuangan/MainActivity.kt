package com.example.aplikasikeuangan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.aplikasikeuangan.navigation.AppNavigation
import com.example.aplikasikeuangan.ui.theme.AplikasiKeuanganTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AplikasiKeuanganTheme {
                AppNavigation()
            }
        }
    }
}