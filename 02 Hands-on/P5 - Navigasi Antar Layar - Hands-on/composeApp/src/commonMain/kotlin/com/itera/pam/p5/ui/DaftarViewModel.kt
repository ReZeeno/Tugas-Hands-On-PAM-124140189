package com.itera.pam.p5.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p5.data.SumberLaporan
import com.itera.pam.p5.data.pesanUntuk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DaftarViewModel(private val sumber: SumberLaporan) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    init {
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            _uiState.value = try {
                val laporan = sumber.muat()
                if (laporan.isEmpty()) DaftarUiState.Kosong
                else DaftarUiState.Berhasil(laporan)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DaftarUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}
