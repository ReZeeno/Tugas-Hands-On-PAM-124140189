package com.itera.pam.p5.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itera.pam.p5.data.SumberLaporanOffline
import com.itera.pam.p5.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Offline-first: daftar selalu berasal dari database. Kegagalan jaringan
 * hanya menjadi pesan kecil, bukan menggantikan daftar.
 */
class DaftarViewModel(private val sumber: SumberLaporanOffline) : ViewModel() {
    val laporan: StateFlow<List<Laporan>> = sumber.pantauSemua()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan = _pesan.asStateFlow()

    init {
        segarkan()
    }

    fun segarkan() {
        viewModelScope.launch {
            _pesan.value = try {
                sumber.segarkan()
                null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                "Offline. Menampilkan data terakhir."
            }
        }
    }
}
