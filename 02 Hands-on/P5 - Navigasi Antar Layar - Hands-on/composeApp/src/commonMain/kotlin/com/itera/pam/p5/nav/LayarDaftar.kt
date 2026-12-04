package com.itera.pam.p5.nav

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p5.data.PenyimpananLaporan
import com.itera.pam.p5.ui.DaftarLaporan

@Composable
fun LayarDaftar(
    onBukaDetail: (Int) -> Unit,
    onBukaForm: () -> Unit
) {
    val semua by PenyimpananLaporan.daftar.collectAsState()

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = onBukaForm) {
                Text("+ Lapor")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            Text(
                text = "Laporan Kampus",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )
            DaftarLaporan(
                semua = semua,
                onPilih = { laporan -> onBukaDetail(laporan.id) },
                modifier = Modifier.weight(1f),
                // Ruang bawah supaya kartu terakhir tidak tertutup FAB.
                contentPadding = PaddingValues(
                    start = 16.dp,
                    top = 0.dp,
                    end = 16.dp,
                    bottom = 88.dp
                )
            )
        }
    }
}
