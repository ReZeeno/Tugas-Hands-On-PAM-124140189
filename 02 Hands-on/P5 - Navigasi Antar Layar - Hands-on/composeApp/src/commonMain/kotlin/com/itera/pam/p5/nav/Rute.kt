package com.itera.pam.p5.nav

import kotlinx.serialization.Serializable

// Lima rute LaporKampus. Tiga rute pertama menjadi tab menu bawah,
// dua sisanya layar turunan yang dibuka dari Beranda.
@Serializable
data object RuteBeranda

@Serializable
data object RuteAsisten

@Serializable
data object RuteProfil

@Serializable
data class RuteDetail(val id: Int)

@Serializable
data object RuteForm
