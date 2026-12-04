package com.itera.pam.p5.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itera.pam.p5.data.SumberLaporan
import com.itera.pam.p5.db.DrafQueries

@Composable
fun FormLaporanScreen(
    sumber: SumberLaporan,
    drafQueries: DrafQueries,
    selesai: (Int) -> Unit = {},
    batal: () -> Unit = {},
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel(sumber, drafQueries) }
) {
    val state by vm.uiState.collectAsState()

    // Kembali hanya kalau server benar-benar menerima laporan. Pesan error
    // tidak boleh memicu navigasi.
    LaunchedEffect(state.pesan, state.idTersimpan) {
        val idBaru = state.idTersimpan
        if (state.pesan == "Laporan terkirim" && idBaru != null) {
            vm.selesaiDitangani()
            selesai(idBaru)
        }
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Laporan baru", style = MaterialTheme.typography.headlineSmall)

            KolomTeks(
                label = "Judul",
                value = state.judul,
                isError = state.galatJudul != null,
                keterangan = state.galatJudul,
                onValueChange = vm::ubahJudul
            )
            KolomTeks(
                label = "Lokasi",
                value = state.lokasi,
                onValueChange = vm::ubahLokasi
            )
            KolomTeks(
                label = "Deskripsi",
                value = state.deskripsi,
                singleLine = false,
                minLines = 3,
                onValueChange = vm::ubahDeskripsi
            )

            state.pesan?.let {
                Text(it, color = MaterialTheme.colorScheme.primary)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = batal,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Batal")
                }
                Button(
                    onClick = vm::kirim,
                    enabled = state.bisaKirim,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
                }
            }
        }
    }
}
