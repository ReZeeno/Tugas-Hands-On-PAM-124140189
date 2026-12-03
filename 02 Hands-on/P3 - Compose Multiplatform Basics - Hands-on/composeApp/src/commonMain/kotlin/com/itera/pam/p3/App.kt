package com.itera.pam.p3

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.itera.pam.p3.latihan.Handson1Screen

@Composable
fun App() {
    MaterialTheme {
        // Ganti Handson1Screen() menjadi Handson2Screen() atau Handson3Screen()
        // untuk menjalankan latihan yang lain.
        Handson1Screen()
    }
}
