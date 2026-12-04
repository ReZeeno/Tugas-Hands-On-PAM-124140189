package com.itera.pam.p4.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p4.model.Laporan
import com.itera.pam.p4.model.label

@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporanSederhana(
                laporan = laporan,
                onKlik = { onPilih(laporan) }
            )
        }
    }
}

@Composable
private fun KartuLaporanSederhana(laporan: Laporan, onKlik: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onKlik() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(laporan.judul, style = MaterialTheme.typography.titleMedium)
            Text(
                text = laporan.lokasi,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (laporan.deskripsi.isNotBlank()) {
                Text(
                    text = laporan.deskripsi,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Text(
                text = laporan.status.label(),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
