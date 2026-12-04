package com.itera.pam.p4.data

import com.itera.pam.p4.model.Laporan
import com.itera.pam.p4.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

private val contohLaporan = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti"))
)

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contohLaporan)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String, deskripsi: String = "") = _daftar.update { lama ->
        val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
        lama + Laporan(
            id = idBaru,
            judul = judul,
            lokasi = lokasi,
            fotoUrl = null,
            deskripsi = deskripsi
        )
    }
}
