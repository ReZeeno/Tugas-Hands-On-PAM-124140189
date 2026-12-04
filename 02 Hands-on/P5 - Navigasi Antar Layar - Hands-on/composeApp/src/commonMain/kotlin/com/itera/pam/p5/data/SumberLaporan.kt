package com.itera.pam.p5.data

import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/**
 * Sumber data sederhana dari Modul 2. Detail cukup menerima id, lalu
 * memantau perubahan data lewat [pantau].
 */
interface SumberLaporan {
    val daftar: StateFlow<List<Laporan>>
    fun pantau(id: Int): Flow<Laporan?>

    /** Mengembalikan id laporan baru supaya layar bisa langsung membuka detailnya. */
    fun tambah(judul: String, lokasi: String, deskripsi: String = ""): Int

    fun ubahStatus(id: Int, status: StatusLaporan)
}
