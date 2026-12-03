package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun TombolAksi() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = { }) { Text("Kirim Laporan") }
        OutlinedButton(onClick = { }) { Text("Simpan Draf") }
        TextButton(onClick = { }) { Text("Batal") }
    }
}
