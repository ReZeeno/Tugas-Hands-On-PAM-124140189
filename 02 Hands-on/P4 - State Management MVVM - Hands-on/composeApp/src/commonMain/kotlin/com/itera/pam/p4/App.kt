package com.itera.pam.p4

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p4.latihan.Handson1Screen
import com.itera.pam.p4.latihan.Handson2Screen
import com.itera.pam.p4.latihan.Handson3Screen
import com.itera.pam.p4.tugas.ProfileApp

private enum class Screen(val label: String) {
    Menu("Menu"),
    Latihan1("Latihan 1 - Counter dengan State"),
    Latihan2("Latihan 2 - Form + State Hoisting"),
    Latihan3("Latihan 3 - Todo App + ViewModel"),
    Tugas4("Tugas 4 - Form Laporan MVVM"),
    Profil("Tugas 4 - Profile App MVVM")
}

@Composable
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            if (screen == Screen.Menu) {
                MenuScreen(onPilih = { screen = it })
            } else {
                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp)
                ) {
                    Button(onClick = { screen = Screen.Menu }) {
                        Text("< Kembali ke Menu")
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        when (screen) {
                            Screen.Latihan1 -> Handson1Screen()
                            Screen.Latihan2 -> Handson2Screen()
                            Screen.Latihan3 -> Handson3Screen()
                            Screen.Tugas4 -> Tugas4App()
                            Screen.Profil -> ProfileApp()
                            Screen.Menu -> Unit
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MenuScreen(onPilih: (Screen) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Hands-on Pertemuan 4")
        Text("State Management (MVVM)")
        Screen.entries.filter { it != Screen.Menu }.forEach { s ->
            Button(onClick = { onPilih(s) }) {
                Text(s.label)
            }
        }
    }
}
