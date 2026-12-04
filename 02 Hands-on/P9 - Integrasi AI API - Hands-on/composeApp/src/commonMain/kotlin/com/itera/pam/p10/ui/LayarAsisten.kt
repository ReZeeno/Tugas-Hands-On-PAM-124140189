package com.itera.pam.p10.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itera.pam.p10.ai.AsistenLaporan
import com.itera.pam.p10.ai.AsistenPalsu

@Composable
fun LayarAsisten(
    asisten: AsistenLaporan = AsistenPalsu(),
    vm: AsistenViewModel = viewModel { AsistenViewModel(asisten) }
) {
    val state by vm.ui.collectAsState()
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Asisten LaporKampus", style = MaterialTheme.typography.headlineSmall)
        Text("Tulis deskripsi kerusakan, lalu minta saran kategori, gedung, dan urgensi.")

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi kerusakan") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = deskripsi.isNotBlank() && state != AsistenUiState.Memuat
        ) {
            Text(if (state == AsistenUiState.Memuat) "Meminta saran..." else "Minta saran")
        }

        when (val s = state) {
            AsistenUiState.Kosong -> {
                Text("Hasil AI akan tampil di sini sebagai saran yang bisa diubah.")
            }

            AsistenUiState.Memuat -> {
                CircularProgressIndicator()
                Text("AI sedang menyusun saran...")
            }

            is AsistenUiState.Saran -> {
                KartuSaran(
                    saran = s.isi,
                    onPakai = { vm.abaikan() },
                    onAbaikan = vm::abaikan
                )
                Text("Saran hanya bantuan. Pelapor tetap yang memutuskan.")
            }

            is AsistenUiState.Gagal -> {
                Text(s.pesan)
                Text("Form tetap bisa diisi manual tanpa AI.")
                TextButton(onClick = { vm.minta(deskripsi) }) {
                    Text("Coba lagi")
                }
            }
        }
    }
}