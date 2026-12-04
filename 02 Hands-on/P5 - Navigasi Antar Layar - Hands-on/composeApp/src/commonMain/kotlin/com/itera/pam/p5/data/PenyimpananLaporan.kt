package com.itera.pam.p5.data

import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

private val contohLaporan = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
    Laporan(4, "Kursi rusak", "GKU 1 R105", null),
    Laporan(5, "WiFi lambat", "Lab Informatika", null, StatusLaporan.Diproses("Tim IT")),
    Laporan(6, "Sampah menumpuk", "Kantin", null),
    Laporan(7, "Lampu koridor mati", "GKU 2 Lantai 3", null)
)

object PenyimpananLaporan : SumberLaporan {
    private val _daftar = MutableStateFlow(contohLaporan)

    override val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    override fun pantau(id: Int): Flow<Laporan?> =
        daftar.map { semua -> semua.find { it.id == id } }

    override fun tambah(judul: String, lokasi: String, deskripsi: String): Int {
        val idBaru = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1
        _daftar.update { lama ->
            lama + Laporan(
                id = idBaru,
                judul = judul,
                lokasi = lokasi,
                fotoUrl = null,
                deskripsi = deskripsi
            )
        }
        return idBaru
    }

    override fun ubahStatus(id: Int, status: StatusLaporan) =
        _daftar.update { lama ->
            lama.map { laporan ->
                if (laporan.id == id) laporan.copy(status = status) else laporan
            }
        }
}
