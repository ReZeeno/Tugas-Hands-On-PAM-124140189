package com.itera.pam.p10.di

import com.itera.pam.p10.ai.AsistenLaporan
import com.itera.pam.p10.ai.AsistenPalsu
import com.itera.pam.p10.ai.buatClientGemini
import com.itera.pam.p10.ui.AsistenViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single { buatClientGemini() }
    // Ganti satu baris ini untuk memakai Gemini asli:
    // single<AsistenLaporan> { AsistenGemini(get(), GEMINI_API_KEY) }
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { AsistenViewModel(get()) }
}