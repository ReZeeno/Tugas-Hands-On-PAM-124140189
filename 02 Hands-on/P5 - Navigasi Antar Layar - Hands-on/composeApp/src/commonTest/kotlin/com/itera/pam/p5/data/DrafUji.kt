package com.itera.pam.p5.data

/** Fake penyimpan draf untuk test, tanpa SQLDelight. */
class DrafUji : PenyimpanDraf {
    var isi: Pair<String, String>? = null

    override fun ambil(): Pair<String, String>? = isi

    override fun simpan(judul: String, lokasi: String) {
        isi = judul to lokasi
    }

    override fun hapus() {
        isi = null
    }
}