package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itera.pam.p3.model.Laporan

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(12.dp)
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = verticalArrangement
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { Text(it.judul) }
    }
}

@Composable
fun LayarDaftarSpacedBy() {
    LayarDaftar(contohLaporan, Arrangement.spacedBy(12.dp))
}

@Composable
fun LayarDaftarSpaceBetween() {
    LayarDaftar(contohLaporan, Arrangement.SpaceBetween)
}

@Composable
fun LayarDaftarCenter() {
    LayarDaftar(contohLaporan, Arrangement.Center)
}
