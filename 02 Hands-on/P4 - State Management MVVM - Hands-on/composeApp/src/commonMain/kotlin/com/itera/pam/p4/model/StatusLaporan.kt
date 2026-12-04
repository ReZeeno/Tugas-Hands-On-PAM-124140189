package com.itera.pam.p4.model

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    is StatusLaporan.Diproses -> "Diproses oleh $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
}
