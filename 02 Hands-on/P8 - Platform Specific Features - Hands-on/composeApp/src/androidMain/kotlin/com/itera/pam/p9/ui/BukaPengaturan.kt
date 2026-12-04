package com.itera.pam.p9.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings

/** Membuka halaman Pengaturan aplikasi setelah izin ditolak permanen. */
fun bukaPengaturan(context: Context) {
    val intent = Intent(
        Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
        Uri.fromParts("package", context.packageName, null)
    )
    context.startActivity(intent)
}
