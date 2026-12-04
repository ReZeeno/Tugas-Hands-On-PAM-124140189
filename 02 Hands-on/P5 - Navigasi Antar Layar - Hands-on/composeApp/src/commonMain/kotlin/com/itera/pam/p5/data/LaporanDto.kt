package com.itera.pam.p5.data

import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.model.StatusLaporan
import kotlinx.serialization.Serializable

/**
 * Bentuk data persis seperti yang dikirim jsonplaceholder /posts.
 * userId sengaja tidak ditulis supaya kunci tambahan dari server tetap terlihat
 * saat pengujian ignoreUnknownKeys.
 */
@Serializable
data class LaporanDto(
    val id: Int,
    val title: String,
    val body: String
)

@Serializable
data class LaporanBaruDto(
    val title: String,
    val body: String,
    val userId: Int = 1
)

/** Menerjemahkan DTO dari server menjadi model Laporan milik aplikasi. */
fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = title,
    lokasi = body,
    fotoUrl = null,
    status = StatusLaporan.Baru
)
