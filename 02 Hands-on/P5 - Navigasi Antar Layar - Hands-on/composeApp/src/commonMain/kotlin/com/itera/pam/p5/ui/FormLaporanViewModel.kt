package com.itera.pam.p5.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p5.data.PenyimpananLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) = _uiState.update {
        it.copy(judul = teks.take(40))
    }

    fun ubahLokasi(teks: String) = _uiState.update {
        it.copy(lokasi = teks)
    }

    fun ubahDeskripsi(teks: String) = _uiState.update {
        it.copy(deskripsi = teks)
    }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            delay(800) // Modul 6: diganti panggilan server
            val state = _uiState.value
            val idBaru = PenyimpananLaporan.tambah(
                judul = state.judul.trim(),
                lokasi = state.lokasi.trim(),
                deskripsi = state.deskripsi.trim()
            )
            _uiState.value = FormLaporanUiState(
                pesan = "Laporan terkirim",
                idTersimpan = idBaru
            )
        }
    }

    /** Supaya LaunchedEffect di layar tidak terpicu lagi saat kembali. */
    fun selesaiDitangani() = _uiState.update {
        it.copy(idTersimpan = null)
    }
}
