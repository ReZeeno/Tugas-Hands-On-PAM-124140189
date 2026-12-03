package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Contoh contentDescription untuk aplikasi kelompok "Pengingat Tugas Kuliah".
// Repo kelompok (Week 3/Week 4) belum memakai Icon: FAB masih berupa Text("+")
// dan status masih berupa LabelStatus berbasis teks. Tiga ikon di bawah ini
// mengikuti elemen yang memang ada di aplikasi: tambah tugas, tenggat, dan status.
@Composable
fun ContohContentDescriptionIkon() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Ikon pada FAB: satu-satunya penanda aksi, jadi wajib punya deskripsi.
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Tambah tugas baru",
            modifier = Modifier.size(32.dp)
        )
        // Ikon tenggat. Kalau diletakkan tepat di samping Text("Tenggat: ..."),
        // ganti menjadi null supaya tanggal tidak dibacakan dua kali.
        Icon(
            imageVector = Icons.Default.DateRange,
            contentDescription = "Tenggat tugas",
            modifier = Modifier.size(32.dp)
        )
        // Ikon status selesai. Kalau LabelStatus sudah menulis "Selesai: ...",
        // ganti menjadi null karena teks di sebelahnya sudah menjelaskan status.
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = "Tugas selesai",
            modifier = Modifier.size(32.dp)
        )
    }
}
