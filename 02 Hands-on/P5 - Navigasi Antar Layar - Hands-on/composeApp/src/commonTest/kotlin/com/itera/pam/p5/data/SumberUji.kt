package com.itera.pam.p5.data

import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOf

/** Fake sumber data untuk test: cepat, bisa diatur gagal, bisa diperiksa. */
class SumberUji : SumberLaporan {
    val terkirim = mutableListOf<Laporan>()
    var gagal = false

    private val _daftar = MutableStateFlow<List<Laporan>>(emptyList())
    override val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    override fun pantau(id: Int): Flow<Laporan?> =
        flowOf(terkirim.firstOrNull { it.id == id })

    override suspend fun muat(): List<Laporan> = terkirim.toList()

    override suspend fun ambil(id: Int): Laporan = terkirim.first { it.id == id }

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan {
        if (gagal) error("internet kampus mati")
        val hasil = Laporan(
            id = terkirim.size + 1,
            judul = judul,
            lokasi = lokasi,
            fotoUrl = null,
            deskripsi = deskripsi
        )
        terkirim += hasil
        _daftar.value = terkirim.toList()
        return hasil
    }

    override fun ubahStatus(id: Int, status: StatusLaporan) {
        // Tidak dipakai di test ini.
    }
}