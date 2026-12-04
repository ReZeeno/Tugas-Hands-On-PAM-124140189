package com.itera.pam.p5.data

import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/**
 * Sumber data yang dipakai layar. Layar hanya kenal interface ini, sehingga
 * sumber lokal dan sumber jaringan bisa ditukar tanpa mengubah layar.
 */
interface SumberLaporan {
    val daftar: StateFlow<List<Laporan>>
    fun pantau(id: Int): Flow<Laporan?>

    /** Mengambil seluruh laporan dari sumber dan memperbarui cache. */
    suspend fun muat(): List<Laporan>

    /** Mengambil satu laporan berdasarkan id. */
    suspend fun ambil(id: Int): Laporan

    /** Mengirim laporan baru dan mengembalikan laporan yang disimpan server. */
    suspend fun kirim(judul: String, lokasi: String, deskripsi: String = ""): Laporan

    fun ubahStatus(id: Int, status: StatusLaporan)
}
