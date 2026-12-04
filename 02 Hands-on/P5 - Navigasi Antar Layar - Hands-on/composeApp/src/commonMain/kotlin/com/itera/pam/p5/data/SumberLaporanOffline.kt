package com.itera.pam.p5.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p5.db.LaporKampusDb
import com.itera.pam.p5.db.LaporanEntity
import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Menerjemahkan baris database menjadi model Laporan milik aplikasi. */
fun LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai("")
        else -> StatusLaporan.Baru
    }
)

/**
 * Offline-first: layar membaca database lewat [pantauSemua], sedangkan
 * [segarkan] menulis hasil dari server ke database.
 */
class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi
) {
    fun pantauSemua(): Flow<List<Laporan>> =
        db.laporanQueries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keLaporan() } }

    suspend fun segarkan() {
        val dariServer = api.semua() // bisa gagal
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach {
                db.laporanQueries.simpan(
                    id = it.id.toLong(),
                    judul = it.title,
                    lokasi = it.body,
                    status = "Baru",
                    petugas = null
                )
            }
        }
    }
}
