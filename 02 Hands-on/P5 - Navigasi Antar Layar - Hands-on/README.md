# Hands-on Pertemuan 5 — Navigasi Antar Layar, Passing Data

Proyek Kotlin Multiplatform (KMP) + Compose Multiplatform untuk 3 latihan praktikum Pertemuan 5 (IF25-22017 — Pengembangan Aplikasi Mobile, ITERA), dengan struktur yang sama seperti `P1 - Pengenalan MK dan Setup Environment - Hands-on/` (satu modul `composeApp` dengan `commonMain`/`androidMain`/`iosMain`/`desktopMain`).

Proyek ini berisi tiga latihan navigasi dan aplikasi **LaporKampus** dengan lima layar bertipe. Materi mengikuti slide `P5 Navigasi Antar Layar.pdf` dan RPS Minggu 5: *"Mahasiswa membuat aplikasi multi-screen dengan navigasi"*, Bahan Kajian: Navigation Component, NavHost, NavController, Arguments, Bottom Navigation, Drawer.

## Capaian Pembelajaran

- Menggunakan `NavHost` dan `NavController` untuk navigasi antar layar
- Mengirim data antar layar lewat route arguments (`navArgument`)
- Membuat Bottom Navigation multi-tab yang mempertahankan state tiap tab
- Memahami konsep back stack dan cara mengelolanya (`popBackStack`, `popUpTo`)

## Cara Menjalankan

1. Buka folder **"P5 - Navigasi Antar Layar - Hands-on"** ini di Android Studio (`File > Open`) sebagai proyek terpisah, lalu tunggu Gradle sync selesai.
2. Pilih salah satu run configuration:
   - **Android** — pilih configuration `composeApp`, pilih emulator/device, klik ▶️ (atau `./gradlew :composeApp:installDebug`).
   - **Desktop** — jalankan `./gradlew :composeApp:run` dari terminal.
   - **iOS** *(khusus Mac + Xcode)* — proyek ini tidak menyertakan folder `iosApp/` (proyek Xcode). Buat proyek baru lewat [kmp.jetbrains.com](https://kmp.jetbrains.com), lalu salin isi `composeApp/src/` dari folder ini ke proyek barumu.
3. Dari menu utama `App.kt`, pilih **Tugas 5 - LaporKampus (NavHost)**, Latihan 1/2/3, atau Tantangan rute bertipe. Menu luar ini hanya pemilih latihan; navigasi di dalam aplikasi memakai `NavHost` dan `NavController` sungguhan.
4. Semua TODO di folder `latihan/` sudah diisi sebagai contoh. Bandingkan dengan penjelasan di bawah.

## Aplikasi LaporKampus (Tugas 5)

Lima layar bertipe di `nav/Rute.kt`:

```text
RuteBeranda ──(ketuk kartu)──> RuteDetail(id)
     │
     └──(tombol Lapor)───────> RuteForm ──(simpan)──> RuteDetail(id baru)

Menu bawah tiga tab: RuteBeranda | RuteAsisten | RuteProfil
```

- `RuteBeranda` menampilkan daftar laporan dari `PenyimpananLaporan`.
- `RuteDetail(id)` hanya menerima id, lalu `DetailViewModel` memantau sumber data sendiri. Tiga keadaan: **Memuat**, **tidak ditemukan**, dan **data siap**.
- `RuteForm` memakai `FormLaporanViewModel`. Setelah `tersimpan`, `LaunchedEffect` memanggil `selesai(id)` dan `popUpTo<RuteBeranda>()` membuang Form dari back stack sebelum membuka detail laporan baru.
- `RuteAsisten` disiapkan untuk fitur AI minggu 9.
- `RuteProfil` berisi kolom dan penghitung `rememberSaveable` untuk membuktikan `saveState` + `restoreState` pada menu bawah.
- `pindahTab()` di `nav/PindahTab.kt` memakai `popUpTo(findStartDestination) { saveState = true }`, `launchSingleTop = true`, dan `restoreState = true`.

## Daftar Latihan

### 1. `Handson1NavHostDasar.kt` — NavHost & NavController Dasar
Hubungkan 2 layar ("home" dan "detail") dengan `NavHost` + `NavController`: tombol di Home memanggil `navController.navigate("detail")`, tombol di Detail memanggil `navController.popBackStack()`.

- **Konsep:** `rememberNavController()`, `NavHost`, `composable(route)`, `navigate()`, `popBackStack()`.

### 2. `Handson2PassingData.kt` — Passing Data via Arguments
Daftar item di Home, tap salah satu untuk membuka Detail dengan `itemId` yang benar, dikirim lewat route argument (`"detail/{itemId}"`).

- **Konsep:** `navArgument`, `NavType.IntType`, membaca `backStackEntry.arguments`.
- **Tantangan:** `Handson2ScreenBertipe()` memakai `@Serializable RuteDetailItem(itemId)` dan `backStackEntry.toRoute<RuteDetailItem>()`.

### 3. `Handson3BottomNavigation.kt` — Bottom Navigation
3 tab (Home/Search/Profil) dengan `NavigationBar` + `NavigationBarItem`, terhubung ke satu `NavHost`.

- **Perbaikan bug:** `navigate()` sekarang memakai `popUpTo(findStartDestination) { saveState = true }`, `launchSingleTop = true`, dan `restoreState = true`, sehingga back stack tidak menumpuk.
- **Konsep:** `NavigationBar`, `currentBackStackEntryAsState()`, `popUpTo` + `saveState`, `launchSingleTop`, `restoreState`.

## Troubleshooting

| Error | Penyebab | Solusi |
|---|---|---|
| `IllegalArgumentException: Navigation destination that matches route ... cannot be found` | Route yang dipanggil di `navigate()` tidak sama persis dengan yang didaftarkan di `composable(...)`, atau tipe argumen tidak cocok | Pastikan string route (termasuk placeholder `{itemId}`) sama persis, dan tipe `navArgument` sesuai nilai yang dikirim |
| Back stack menumpuk / tombol Back harus ditekan berkali-kali saat pindah tab | `navigate()` dipanggil tanpa `popUpTo` | Tambahkan blok `popUpTo(startDestinationId) { saveState = true }` + `launchSingleTop = true` + `restoreState = true`, seperti di Handson3 |
| Data hilang saat kembali ke tab sebelumnya | Lupa `restoreState = true` pada `navigate()`, atau lupa `saveState = true` pada `popUpTo` | Pasangkan keduanya — salah satu saja tidak cukup |
| Gradle sync gagal resolve `org.jetbrains.androidx.navigation:navigation-compose` | Versi `navigationCompose` di `gradle/libs.versions.toml` (saat ini `2.8.0-alpha10`) mungkin sudah usang | Cek versi stabil terbaru di [Navigation Compose Multiplatform releases](https://maven.google.com) atau dokumentasi resmi, lalu update `libs.versions.toml` |
| `Unresolved reference: toRoute` atau `Serializable` | Plugin serialization belum dipasang | Tambahkan `alias(libs.plugins.kotlinSerialization)` di `composeApp/build.gradle.kts` dan `libs.kotlinx.serialization.json` |
| `Navigation destination that matches route ... cannot be found` pada rute bertipe | Kelas rute tidak diberi `@Serializable`, atau `navigate()` memakai objek yang berbeda dari `composable<T>` | Samakan kelas rute dan pastikan `@Serializable` ada di `Rute.kt` |

## Sumber Pustaka

- [Navigate with Compose (Android/AndroidX)](https://developer.android.com/develop/ui/compose/navigation)
- [Kotlin Multiplatform Documentation](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)
- [Compose Multiplatform Documentation](https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-multiplatform.html)
