package com.itera.pam.p4.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val galatJudul: String?
        get() = if (judul.isNotEmpty() && judul.trim().length < 3) {
            "Judul minimal 3 huruf"
        } else {
            null
        }

    // Dihitung dari nilai lain, tidak disimpan sendiri.
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 &&
                lokasi.isNotBlank() &&
                !sedangMengirim
}
