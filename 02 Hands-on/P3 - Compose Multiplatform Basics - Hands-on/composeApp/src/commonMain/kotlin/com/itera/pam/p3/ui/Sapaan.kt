package com.itera.pam.p3.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp

@Composable
fun SapaanPelapor(nama: String) {
    Text(
        text = "Halo, $nama",
        fontSize = 24.sp
    )
}

// Contoh yang SALAH (jangan dipakai): memanggil composable dari fungsi biasa.
//
// fun main() {
//     SapaanPelapor(nama = "Rina")
// }
//
// Pesan error:
// @Composable invocations can only happen from the context of a @Composable function
//
// Perbaikan: beri anotasi @Composable pada pemanggil, atau panggil dari composable lain.
//
// @Composable
// fun App() {
//     SapaanPelapor(nama = "Rina")
// }
