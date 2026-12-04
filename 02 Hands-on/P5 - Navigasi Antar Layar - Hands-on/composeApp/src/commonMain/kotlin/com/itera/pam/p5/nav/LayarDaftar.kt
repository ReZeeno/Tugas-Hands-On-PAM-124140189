package com.itera.pam.p5.nav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itera.pam.p5.data.SumberLaporan
import com.itera.pam.p5.ui.DaftarLaporan
import com.itera.pam.p5.ui.DaftarUiState
import com.itera.pam.p5.ui.DaftarViewModel

@Composable
fun LayarDaftar(
    sumber: SumberLaporan,
    onBukaDetail: (Int) -> Unit,
    onBukaForm: () -> Unit,
    vm: DaftarViewModel = viewModel { DaftarViewModel(sumber) }
) {
    val state by vm.uiState.collectAsState()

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
            when (val s = state) {
                DaftarUiState.Memuat -> {
                    Box(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is DaftarUiState.Berhasil -> {
                    DaftarLaporan(
                        semua = s.laporan,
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

                DaftarUiState.Kosong -> {
                    PesanDaftar(
                        pesan = "Belum ada laporan.",
                        onCobaLagi = vm::muat,
                        modifier = Modifier.weight(1f)
                    )
                }

                is DaftarUiState.Gagal -> {
                    PesanDaftar(
                        pesan = s.pesan,
                        onCobaLagi = vm::muat,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun PesanDaftar(
    pesan: String,
    onCobaLagi: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(pesan)
            Button(onClick = onCobaLagi) {
                Text("Coba lagi")
            }
        }
    }
}
