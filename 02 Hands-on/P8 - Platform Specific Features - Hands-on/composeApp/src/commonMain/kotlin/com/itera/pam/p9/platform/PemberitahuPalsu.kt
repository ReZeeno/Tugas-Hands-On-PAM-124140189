package com.itera.pam.p9.platform

/** Versi palsu: menyimpan setiap pesan ke list, tanpa notifikasi sungguhan. */
class PemberitahuPalsu : Pemberitahu {
    val pesan = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        pesan.add("$judul: $isi")
    }
}
