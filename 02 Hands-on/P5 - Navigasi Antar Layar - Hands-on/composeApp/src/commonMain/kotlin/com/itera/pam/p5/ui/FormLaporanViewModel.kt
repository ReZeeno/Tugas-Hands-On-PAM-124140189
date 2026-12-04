package com.itera.pam.p5.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p5.data.SumberLaporan
import com.itera.pam.p5.data.pesanUntuk
import com.itera.pam.p5.db.DrafQueries
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: SumberLaporan,
    private val drafQueries: DrafQueries
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    init {
        // Draf lama dimasukkan kembali ke form saat ViewModel dibuat.
        drafQueries.ambilDraf().executeAsOneOrNull()?.let { draf ->
            _uiState.update { it.copy(judul = draf.judul, lokasi = draf.lokasi) }
        }
        // Setiap perubahan disimpan otomatis, menunggu berhenti mengetik 500 ms.
        viewModelScope.launch {
            _uiState.debounce(500).collect {
                drafQueries.simpanDraf(it.judul, it.lokasi)
            }
        }
    }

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
        val state = _uiState.value
        if (!state.bisaKirim) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            try {
                val laporan = sumber.kirim(
                    judul = state.judul.trim(),
                    lokasi = state.lokasi.trim(),
                    deskripsi = state.deskripsi.trim()
                )
                drafQueries.hapusDraf()
                _uiState.value = FormLaporanUiState(
                    pesan = "Laporan terkirim",
                    idTersimpan = laporan.id
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(sedangMengirim = false, pesan = pesanUntuk(e))
                }
            }
        }
    }

    /** Supaya LaunchedEffect di layar tidak terpicu lagi saat kembali. */
    fun selesaiDitangani() = _uiState.update {
        it.copy(idTersimpan = null)
    }
}
