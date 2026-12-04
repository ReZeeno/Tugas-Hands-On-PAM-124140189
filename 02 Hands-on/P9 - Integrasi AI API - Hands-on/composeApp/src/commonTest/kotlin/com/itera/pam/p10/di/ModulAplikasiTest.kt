package com.itera.pam.p10.di

import com.itera.pam.p10.ai.AsistenGagal
import com.itera.pam.p10.ai.AsistenLaporan
import com.itera.pam.p10.ui.AsistenUiState
import com.itera.pam.p10.ui.AsistenViewModel
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

val modulUji = module {
    single<AsistenLaporan> { AsistenGagal() }
}

class ModulAplikasiTest : KoinTest {

    @BeforeTest
    fun mulai() {
        startKoin {
            modules(uiModule, modulUji)
        }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun asistenViewModelDirakitKoin() {
        val vm = get<AsistenViewModel>()
        assertEquals(AsistenUiState.Kosong, vm.ui.value)
    }
}