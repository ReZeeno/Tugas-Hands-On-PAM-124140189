package com.itera.pam.p5.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
    /** Id laporan yang baru tersimpan, null kalau belum ada. */
    val idTersimpan: Int? = null
) {
    val tersimpan: Boolean
        get() = idTersimpan != null

    val galatJudul: String?
        get() = if (judul.isNotEmpty() && judul.trim().length < 3) {
            "Judul minimal 3 huruf"
        } else {
            null
        }

    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 &&
                lokasi.isNotBlank() &&
                !sedangMengirim
}
