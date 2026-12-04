package com.itera.pam.p4.tugas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProfileApp(vm: ProfileViewModel = viewModel { ProfileViewModel() }) {
    val state by vm.uiState.collectAsState()
    val colors = if (state.darkMode) darkColorScheme() else lightColorScheme()

    MaterialTheme(colorScheme = colors) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Profil",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.weight(1f)
                    )
                    Text("Dark mode", fontSize = 12.sp)
                    Switch(
                        checked = state.darkMode,
                        onCheckedChange = { vm.toggleDarkMode() }
                    )
                }

                if (state.sedangEdit) {
                    FormEditProfil(
                        nama = state.namaDraft,
                        bio = state.bioDraft,
                        email = state.emailDraft,
                        telepon = state.teleponDraft,
                        lokasi = state.lokasiDraft,
                        bisaSimpan = state.bisaSimpan,
                        onNamaChange = vm::ubahNama,
                        onBioChange = vm::ubahBio,
                        onEmailChange = vm::ubahEmail,
                        onTeleponChange = vm::ubahTelepon,
                        onLokasiChange = vm::ubahLokasi,
                        onSimpan = vm::simpan,
                        onBatal = vm::batalEdit
                    )
                } else {
                    HeaderProfil(nama = state.nama, bio = state.bio)
                    KartuInfo(state)
                    Button(
                        onClick = vm::mulaiEdit,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Edit Profil")
                    }
                    TombolHubungi(onKlik = { })
                }
            }
        }
    }
}

// Stateless: semua nilai dan event datang dari ProfileApp (state hoisting).
@Composable
private fun FormEditProfil(
    nama: String,
    bio: String,
    email: String,
    telepon: String,
    lokasi: String,
    bisaSimpan: Boolean,
    onNamaChange: (String) -> Unit,
    onBioChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onTeleponChange: (String) -> Unit,
    onLokasiChange: (String) -> Unit,
    onSimpan: () -> Unit,
    onBatal: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Edit Profil", style = MaterialTheme.typography.titleLarge)
        KolomProfil("Nama", nama, onNamaChange)
        KolomProfil("Bio", bio, onBioChange)
        KolomProfil("Email", email, onEmailChange)
        KolomProfil("Telepon", telepon, onTeleponChange)
        KolomProfil("Lokasi", lokasi, onLokasiChange)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onBatal,
                modifier = Modifier.weight(1f)
            ) {
                Text("Batal")
            }
            Button(
                onClick = onSimpan,
                enabled = bisaSimpan,
                modifier = Modifier.weight(1f)
            ) {
                Text("Simpan")
            }
        }
    }
}

@Composable
private fun KolomProfil(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun HeaderProfil(nama: String, bio: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Foto profil $nama",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(56.dp)
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text = nama,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = bio,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun KartuInfo(state: ProfileUiState) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            BarisInfo(Icons.Default.Email, "Email", state.email)
            BarisInfo(Icons.Default.Phone, "Telepon", state.telepon)
            BarisInfo(Icons.Default.Place, "Lokasi", state.lokasi)
        }
    }
}

@Composable
private fun BarisInfo(
    ikon: ImageVector,
    label: String,
    nilai: String
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = ikon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.width(12.dp))
        Column {
            Text(label, fontSize = 12.sp, color = Color.Gray)
            Text(nilai)
        }
    }
}

@Composable
private fun TombolHubungi(onKlik: () -> Unit) {
    Button(
        onClick = onKlik,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Hubungi Saya")
    }
}
