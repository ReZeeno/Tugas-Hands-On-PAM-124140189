package com.itera.pam.p4.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Bagian 1 No.1: versi variabel biasa. Nilai berubah di lambda, tetapi
// Compose tidak diberi tahu, jadi layar tidak digambar ulang.
@Composable
fun FormLaporanVariableBiasa() {
    var judul = ""

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Form Laporan - variabel biasa")
        TextField(
            value = judul,
            onValueChange = {
                judul = it
                println(it)
            },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Bagian 1 No.2: remember + mutableStateOf membuat Compose tahu ada perubahan
// dan nilainya tidak dibuat ulang setiap recomposition.
@Composable
fun FormLaporanDenganRemember() {
    var judul by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Form Laporan - remember")
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Bagian 1 No.3: rememberSaveable menyelamatkan nilai sederhana saat layar
// diputar. ViewModel (Bagian 3) dipakai kalau state dan logika lebih besar.
@Composable
fun FormLaporanDenganRememberSaveable() {
    var judul by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Form Laporan - rememberSaveable")
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// Bagian 1 No.4: tiga gaya penulisan state yang sama.
@Composable
fun FormLaporanTigaGaya() {
    var judul1 by remember { mutableStateOf("") }
    val judul2 = remember { mutableStateOf("") }
    val (judul3, setJudul3) = remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Form Laporan - tiga gaya state")
        KolomTeks("Gaya 1 (by)", judul1) { judul1 = it }
        KolomTeks("Gaya 2 (.value)", judul2.value) { judul2.value = it }
        KolomTeks("Gaya 3 (destructuring)", judul3, onValueChange = setJudul3)
    }
}

// Bagian 2: KolomTeks stateless dipakai untuk judul, lokasi, dan deskripsi.
// State tetap di FormLaporanHoisting, lalu turun sebagai value dan naik
// sebagai event onValueChange.
@Composable
fun FormLaporanHoisting() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Form Laporan - state hoisting", style = MaterialTheme.typography.titleMedium)
        KolomTeks("Judul", judul) { judul = it }
        KolomTeks("Lokasi", lokasi) { lokasi = it }
        KolomTeks(
            label = "Deskripsi",
            value = deskripsi,
            singleLine = false,
            minLines = 3
        ) { deskripsi = it }
        Text("Pratinjau: $judul di $lokasi")
        Button(
            onClick = {
                judul = ""
                lokasi = ""
                deskripsi = ""
            }
        ) {
            Text("Kosongkan")
        }
    }
}
