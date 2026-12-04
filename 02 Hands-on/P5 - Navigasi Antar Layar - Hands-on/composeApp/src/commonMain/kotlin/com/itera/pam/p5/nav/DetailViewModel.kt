package com.itera.pam.p5.nav

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p5.data.PenyimpananLaporan
import com.itera.pam.p5.data.SumberLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

/**
 * Detail hanya menerima id, lalu memantau sumber datanya sendiri.
 * Perubahan status dari layar lain ikut terlihat karena sumber yang sama.
 */
class DetailViewModel(
    private val id: Int,
    private val sumber: SumberLaporan = PenyimpananLaporan
) : ViewModel() {

    val uiState: StateFlow<DetailUiState> = sumber.pantau(id)
        // Simulasi memuat sebentar supaya tiga keadaan bisa diamati.
        // Modul 6: diganti permintaan ke server.
        .onStart { delay(400) }
        .map { laporan ->
            DetailUiState(laporan = laporan, sedangMemuat = false)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = DetailUiState()
        )

    fun majukanStatus() {
        val laporan = uiState.value.laporan ?: return
        sumber.ubahStatus(id, laporan.status.berikutnya())
    }
}
