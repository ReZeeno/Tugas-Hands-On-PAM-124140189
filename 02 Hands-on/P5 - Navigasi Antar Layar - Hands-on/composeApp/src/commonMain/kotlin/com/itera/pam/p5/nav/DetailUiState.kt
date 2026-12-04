package com.itera.pam.p5.nav

import com.itera.pam.p5.model.Laporan

data class DetailUiState(
    val laporan: Laporan? = null,
    val sedangMemuat: Boolean = true
) {
    /** Nilai awal null berarti masih memuat; null setelah selesai berarti tidak ada. */
    val tidakDitemukan: Boolean
        get() = !sedangMemuat && laporan == null
}
