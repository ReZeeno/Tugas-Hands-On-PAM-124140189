package com.itera.pam.p4.tugas

data class ProfileUiState(
    val nama: String = "Radhit",
    val bio: String = "Mahasiswa Teknik Informatika ITERA",
    val email: String = "radhit@example.com",
    val telepon: String = "+62 812-3456-7890",
    val lokasi: String = "Bandar Lampung",
    val namaDraft: String = "",
    val bioDraft: String = "",
    val emailDraft: String = "",
    val teleponDraft: String = "",
    val lokasiDraft: String = "",
    val sedangEdit: Boolean = false,
    val darkMode: Boolean = false
) {
    val bisaSimpan: Boolean
        get() = namaDraft.isNotBlank() && emailDraft.isNotBlank()
}
