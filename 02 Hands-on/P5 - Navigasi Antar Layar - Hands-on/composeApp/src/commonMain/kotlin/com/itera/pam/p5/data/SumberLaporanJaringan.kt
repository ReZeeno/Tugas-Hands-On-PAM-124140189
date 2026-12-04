package com.itera.pam.p5.data

import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

/**
 * Sumber laporan dari REST API. DTO diterjemahkan menjadi Laporan aplikasi,
 * sedangkan layar tetap memakai SumberLaporan yang sama seperti sumber lokal.
 */
class SumberLaporanJaringan(private val api: LaporanApi) : SumberLaporan {
    private val _daftar = MutableStateFlow<List<Laporan>>(emptyList())
    override val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    override fun pantau(id: Int): Flow<Laporan?> =
        daftar.map { semua -> semua.find { it.id == id } }

    override suspend fun muat(): List<Laporan> {
        val hasil = api.semua().map { it.keLaporan() }
        _daftar.value = hasil
        return hasil
    }

    override suspend fun ambil(id: Int): Laporan {
        val laporan = api.ambil(id).keLaporan()
        _daftar.update { lama ->
            if (lama.any { it.id == id }) {
                lama.map { if (it.id == id) laporan else it }
            } else {
                lama + laporan
            }
        }
        return laporan
    }

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan {
        val laporan = api.kirim(
            LaporanBaruDto(title = judul, body = lokasi)
        ).keLaporan()
        _daftar.update { lama -> lama + laporan }
        return laporan
    }

    override fun ubahStatus(id: Int, status: StatusLaporan) =
        _daftar.update { lama ->
            lama.map { laporan ->
                if (laporan.id == id) laporan.copy(status = status) else laporan
            }
        }
}
