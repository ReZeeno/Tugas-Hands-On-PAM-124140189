package com.itera.pam.p5.data

import com.itera.pam.p5.db.DrafQueries

/**
 * Interface kecil untuk draf form, supaya ViewModel tidak bergantung langsung
 * pada kelas SQLDelight dan bisa diberi versi uji saat test.
 */
interface PenyimpanDraf {
    fun ambil(): Pair<String, String>?
    fun simpan(judul: String, lokasi: String)
    fun hapus()
}

class PenyimpanDrafSql(private val queries: DrafQueries) : PenyimpanDraf {
    override fun ambil(): Pair<String, String>? =
        queries.ambilDraf().executeAsOneOrNull()?.let { it.judul to it.lokasi }

    override fun simpan(judul: String, lokasi: String) {
        queries.simpanDraf(judul, lokasi)
    }

    override fun hapus() {
        queries.hapusDraf()
    }
}