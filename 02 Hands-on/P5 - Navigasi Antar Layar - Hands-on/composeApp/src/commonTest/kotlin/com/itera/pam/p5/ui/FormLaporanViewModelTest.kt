package com.itera.pam.p5.ui

import com.itera.pam.p5.data.DrafUji
import com.itera.pam.p5.data.SumberUji
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {
    private val sumber = SumberUji()
    private val draf = DrafUji()

    @BeforeTest
    fun mulai() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun kirimBerhasilMengosongkanForm() = runTest {
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()

        assertEquals(1, sumber.terkirim.size)
        assertEquals("", vm.uiState.value.judul)
    }

    @Test
    fun kirimGagalTidakMenghapusIsian() = runTest {
        sumber.gagal = true
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()

        assertEquals("AC mati", vm.uiState.value.judul)
        assertNotNull(vm.uiState.value.pesan)
    }
}