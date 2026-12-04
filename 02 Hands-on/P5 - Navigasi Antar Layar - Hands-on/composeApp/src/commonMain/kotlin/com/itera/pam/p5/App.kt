package com.itera.pam.p5

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.itera.pam.p5.data.LaporanApi
import com.itera.pam.p5.data.SumberLaporan
import com.itera.pam.p5.data.SumberLaporanJaringan
import com.itera.pam.p5.data.PenyimpanDraf
import com.itera.pam.p5.data.PenyimpanDrafSql
import com.itera.pam.p5.data.SumberLaporanOffline
import com.itera.pam.p5.data.buatClient
import com.itera.pam.p5.db.LaporKampusDb
import com.itera.pam.p5.latihan.Handson1Screen
import com.itera.pam.p5.latihan.Handson2Screen
import com.itera.pam.p5.latihan.Handson2ScreenBertipe
import com.itera.pam.p5.latihan.Handson3Screen
import com.itera.pam.p5.nav.LayarAsisten
import com.itera.pam.p5.nav.LayarDaftar
import com.itera.pam.p5.nav.LayarDetail
import com.itera.pam.p5.nav.LayarProfil
import com.itera.pam.p5.nav.RuteAsisten
import com.itera.pam.p5.nav.RuteBeranda
import com.itera.pam.p5.nav.RuteDetail
import com.itera.pam.p5.nav.RuteForm
import com.itera.pam.p5.nav.RuteProfil
import com.itera.pam.p5.nav.pindahTab
import com.itera.pam.p5.ui.FormLaporanScreen

// Menu luar hanya untuk memilih antara aplikasi tugas dan tiga latihan.
// Navigasi di dalam aplikasi LaporKampus memakai NavHost sungguhan.
private enum class Screen(val label: String) {
    Menu("Menu"),
    Aplikasi("Tugas 7 - LaporKampus (Offline-first)"),
    Latihan1("Latihan 1 - NavHost Dasar"),
    Latihan2("Latihan 2 - Passing Data (rute string)"),
    Latihan2Tipe("Tantangan - Passing Data (rute bertipe)"),
    Latihan3("Latihan 3 - Bottom Navigation")
}

@Composable
fun App(database: LaporKampusDb) {
    // Satu HttpClient dan satu sumber jaringan untuk seluruh aplikasi.
    val api = remember { LaporanApi(buatClient()) }
    val sumber: SumberLaporan = remember { SumberLaporanJaringan(api) }
    // Sumber offline membaca database, jaringan hanya menyegarkannya.
    val offline = remember { SumberLaporanOffline(database, api) }
    val draf: PenyimpanDraf = remember { PenyimpanDrafSql(database.drafQueries) }

    MaterialTheme {
        var screen by remember { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            if (screen == Screen.Menu) {
                MenuLatihan(onPilih = { screen = it })
            } else {
                Column(modifier = Modifier.fillMaxSize()) {
                    Button(
                        onClick = { screen = Screen.Menu },
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("< Kembali ke Menu")
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        when (screen) {
                            Screen.Aplikasi -> LaporKampusApp(sumber, offline, draf)
                            Screen.Latihan1 -> Handson1Screen()
                            Screen.Latihan2 -> Handson2Screen()
                            Screen.Latihan2Tipe -> Handson2ScreenBertipe()
                            Screen.Latihan3 -> Handson3Screen()
                            Screen.Menu -> Unit
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MenuLatihan(onPilih: (Screen) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Hands-on Pertemuan 5")
        Text("Navigasi Antar Layar, Passing Data, Bottom Navigation")
        Screen.entries.filter { it != Screen.Menu }.forEach { s ->
            Button(onClick = { onPilih(s) }) {
                Text(s.label)
            }
        }
    }
}

private data class Tab(
    val rute: Any,
    val label: String,
    val ikon: ImageVector
)

private val TAB = listOf(
    Tab(RuteBeranda, "Beranda", Icons.Default.Home),
    Tab(RuteAsisten, "Asisten", Icons.Default.Star),
    Tab(RuteProfil, "Profil", Icons.Default.Person)
)

/**
 * Peta navigasi LaporKampus:
 * RuteBeranda -> RuteDetail(id) lewat kartu, -> RuteForm lewat tombol Lapor.
 * RuteBeranda, RuteAsisten, dan RuteProfil menjadi tiga tab menu bawah.
 */
@Composable
fun LaporKampusApp(
    sumber: SumberLaporan,
    offline: SumberLaporanOffline,
    draf: PenyimpanDraf
) {
    val nav = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val entry by nav.currentBackStackEntryAsState()

                TAB.forEach { tab ->
                    NavigationBarItem(
                        selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                        onClick = { pindahTab(nav, tab.rute) },
                        icon = { Icon(tab.ikon, contentDescription = null) },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.padding(padding)
        ) {
            composable<RuteBeranda> {
                LayarDaftar(
                    sumber = offline,
                    onBukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    onBukaForm = { nav.navigate(RuteForm) }
                )
            }

            composable<RuteDetail> { entry ->
                val rute: RuteDetail = entry.toRoute()
                LayarDetail(
                    id = rute.id,
                    kembali = { nav.popBackStack() },
                    sumber = sumber
                )
            }

            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { idBaru ->
                        // Buang Form dari tumpukan, lalu buka detail laporan baru.
                        nav.navigate(RuteDetail(idBaru)) {
                            popUpTo<RuteBeranda>()
                            launchSingleTop = true
                        }
                    },
                    batal = { nav.popBackStack() },
                    sumber = sumber,
                    draf = draf
                )
            }

            composable<RuteAsisten> { LayarAsisten() }
            composable<RuteProfil> { LayarProfil() }
        }
    }
}
