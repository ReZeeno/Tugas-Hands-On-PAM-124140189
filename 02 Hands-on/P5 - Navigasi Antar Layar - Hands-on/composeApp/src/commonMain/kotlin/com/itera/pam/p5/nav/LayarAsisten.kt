package com.itera.pam.p5.nav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LayarAsisten() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Asisten", style = MaterialTheme.typography.headlineMedium)
        Text("Fitur AI untuk membantu menulis laporan hadir di minggu 9.")
        Text(
            "Sementara ini tab Asisten menjadi penanda bahwa menu bawah " +
                "mempertahankan tiga tujuan utama aplikasi.",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
