package com.itera.pam.p5.data

/**
 * Arti singkat kode status HTTP berdasarkan angka depannya.
 * Cabang 3xx dipakai untuk respons pengalihan (redirect), misalnya 301.
 */
fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil"
    in 300..399 -> "Dialihkan"
    in 400..499 -> "Permintaan keliru"
    in 500..599 -> "Server bermasalah"
    else -> "Kode status tidak dikenal"
}
