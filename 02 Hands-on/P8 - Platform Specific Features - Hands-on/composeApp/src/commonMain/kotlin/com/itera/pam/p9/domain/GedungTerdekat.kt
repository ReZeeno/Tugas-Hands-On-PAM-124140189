package com.itera.pam.p9.domain

import com.itera.pam.p9.platform.Koordinat
import kotlin.math.pow

/**
 * Menghitung gedung terdekat dari posisi. Perhitungan ini ada di commonMain,
 * jadi bisa diuji tanpa GPS sama sekali.
 */
fun gedungTerdekat(posisi: Koordinat, gedung: Map<String, Koordinat>): String? =
    gedung.minByOrNull { (_, g) ->
        (g.lat - posisi.lat).pow(2) + (g.lon - posisi.lon).pow(2)
    }?.key
