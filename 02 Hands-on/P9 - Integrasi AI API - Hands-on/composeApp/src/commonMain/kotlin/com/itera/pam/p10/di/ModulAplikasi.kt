package com.itera.pam.p10.di

import com.itera.pam.p10.ai.AsistenGemini
import com.itera.pam.p10.ai.AsistenLaporan
import com.itera.pam.p10.ai.buatClientGemini
import com.itera.pam.p10.geminiApiKey
import com.itera.pam.p10.ui.AsistenViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single { buatClientGemini() }
    // Untuk demo palsu, ganti satu baris ini dengan:
    // single<AsistenLaporan> { AsistenPalsu() }
    single<AsistenLaporan> { AsistenGemini(get(), geminiApiKey()) }
}

val uiModule = module {
    viewModel { AsistenViewModel(get()) }
}