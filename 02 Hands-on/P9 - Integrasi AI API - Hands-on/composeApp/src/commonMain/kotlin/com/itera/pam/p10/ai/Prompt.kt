package com.itera.pam.p10.ai

/** Prompt empat bagian: peran, konteks, format, contoh; deskripsi di akhir. */
fun susunPrompt(deskripsi: String) = buildString {
    // peran
    appendLine("Kamu membantu admin fasilitas kampus ITERA.")
    // konteks
    appendLine("Gedung: " + GEDUNG.joinToString())
    appendLine("Kategori: " + KATEGORI.joinToString())
    appendLine("Urgensi Tinggi bila membahayakan orang.")
    // format
    appendLine("Jawab hanya dengan JSON sesuai skema.")
    // contoh
    appendLine("Contoh: lampu R305 GKU 2 kedip berarti")
    appendLine("kategori Listrik, gedung GKU 2, urgensi Rendah.")
    append("Deskripsi pelapor: $deskripsi")
}