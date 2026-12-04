package com.itera.pam.p5.model

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()

    /** Status berikutnya untuk tombol "Ubah status" di layar detail. */
    fun berikutnya(): StatusLaporan = when (this) {
        Baru -> Diproses("Petugas kampus")
        is Diproses -> Selesai("Laporan sudah ditangani")
        is Selesai -> Baru
    }
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    is StatusLaporan.Diproses -> "Diproses oleh $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
}
