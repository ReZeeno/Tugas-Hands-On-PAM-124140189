package com.itera.pam.p5.nav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itera.pam.p5.data.SumberLaporan
import com.itera.pam.p5.model.label

@Composable
fun LayarDetail(
    id: Int,
    kembali: () -> Unit,
    sumber: SumberLaporan,
    vm: DetailViewModel = viewModel(key = "detail-$id") { DetailViewModel(id, sumber) }
) {
    val state by vm.uiState.collectAsState()
    val laporan = state.laporan

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = kembali) {
            Text("< Kembali")
        }

        Text(
            text = "Detail Laporan #$id",
            style = MaterialTheme.typography.headlineSmall
        )

        when {
            // Keadaan 1: permintaan masih berjalan.
            state.sedangMemuat -> {
                CircularProgressIndicator()
                Text("Memuat laporan...")
            }

            // Keadaan 2: id tidak ada di sumber data.
            laporan == null -> {
                Text(
                    text = "Laporan tidak ditemukan",
                    style = MaterialTheme.typography.titleMedium
                )
                Text("Tidak ada laporan dengan id $id di sumber data.")
                Button(onClick = kembali) {
                    Text("Kembali ke daftar")
                }
            }

            // Keadaan 3: data siap ditampilkan.
            else -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(laporan.judul, style = MaterialTheme.typography.titleLarge)
                        Text("Lokasi: ${laporan.lokasi}")
                        if (laporan.deskripsi.isNotBlank()) {
                            Text("Deskripsi: ${laporan.deskripsi}")
                        }
                        Text(
                            text = "Status: ${laporan.status.label()}",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Button(
                    onClick = vm::majukanStatus,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Ubah status")
                }
            }
        }
    }
}
