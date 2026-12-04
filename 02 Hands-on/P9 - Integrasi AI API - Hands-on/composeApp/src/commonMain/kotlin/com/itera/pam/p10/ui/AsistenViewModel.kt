package com.itera.pam.p10.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p10.ai.AsistenLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AsistenViewModel(private val asisten: AsistenLaporan) : ViewModel() {
    private val _ui = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val ui: StateFlow<AsistenUiState> = _ui.asStateFlow()

    fun minta(deskripsi: String) {
        if (_ui.value == AsistenUiState.Memuat) return
        viewModelScope.launch {
            _ui.value = AsistenUiState.Memuat
            _ui.value = asisten.sarankan(deskripsi).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = {
                    AsistenUiState.Gagal(
                        "Saran AI belum bisa dibuat. Isi form secara manual."
                    )
                }
            )
        }
    }

    fun abaikan() {
        _ui.value = AsistenUiState.Kosong
    }
}