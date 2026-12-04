package com.itera.pam.p9.platform

/**
 * Kebutuhan fitur platform ditulis di commonMain. Implementasinya berbeda
 * per platform, dan versi palsu dipakai saat pengujian.
 */
interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}
