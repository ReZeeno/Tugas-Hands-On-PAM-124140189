package com.itera.pam.p9.platform

data class Koordinat(val lat: Double, val lon: Double)

/**
 * Kebutuhan lokasi ditulis sebagai interface (bukan expect/actual) karena
 * butuh waktu, bisa gagal, dan perlu dipalsukan saat pengujian.
 */
interface PenyediaLokasi {
    suspend fun sekarang(): Koordinat? // null bila ditolak atau belum didapat
}
