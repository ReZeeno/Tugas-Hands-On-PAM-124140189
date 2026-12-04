package com.itera.pam.p4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p4.data.PenyimpananLaporan
import com.itera.pam.p4.ui.DaftarLaporan
import com.itera.pam.p4.ui.FormLaporanScreen

@Composable
fun Tugas4App() {
    // rememberSaveable hanya untuk posisi layar. State isi form ada di ViewModel.
    var diForm by rememberSaveable { mutableStateOf(false) }
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = { diForm = !diForm }) {
            Text(if (diForm) "Lihat daftar" else "Lapor")
        }

        if (diForm) {
            Box(Modifier.weight(1f)) {
                FormLaporanScreen()
            }
        } else {
            DaftarLaporan(
                semua = daftar,
                onPilih = { },
                modifier = Modifier.weight(1f)
            )
        }
    }
}
