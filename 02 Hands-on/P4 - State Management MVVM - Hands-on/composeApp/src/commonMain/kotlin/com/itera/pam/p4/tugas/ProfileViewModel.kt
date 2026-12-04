package com.itera.pam.p4.tugas

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun mulaiEdit() = _uiState.update {
        it.copy(
            sedangEdit = true,
            namaDraft = it.nama,
            bioDraft = it.bio,
            emailDraft = it.email,
            teleponDraft = it.telepon,
            lokasiDraft = it.lokasi
        )
    }

    fun batalEdit() = _uiState.update {
        it.copy(sedangEdit = false)
    }

    fun simpan() = _uiState.update {
        if (!it.bisaSimpan) {
            it
        } else {
            it.copy(
                nama = it.namaDraft.trim(),
                bio = it.bioDraft.trim(),
                email = it.emailDraft.trim(),
                telepon = it.teleponDraft.trim(),
                lokasi = it.lokasiDraft.trim(),
                sedangEdit = false
            )
        }
    }

    fun ubahNama(teks: String) = _uiState.update { it.copy(namaDraft = teks) }
    fun ubahBio(teks: String) = _uiState.update { it.copy(bioDraft = teks) }
    fun ubahEmail(teks: String) = _uiState.update { it.copy(emailDraft = teks) }
    fun ubahTelepon(teks: String) = _uiState.update { it.copy(teleponDraft = teks) }
    fun ubahLokasi(teks: String) = _uiState.update { it.copy(lokasiDraft = teks) }

    fun toggleDarkMode() = _uiState.update {
        it.copy(darkMode = !it.darkMode)
    }
}
