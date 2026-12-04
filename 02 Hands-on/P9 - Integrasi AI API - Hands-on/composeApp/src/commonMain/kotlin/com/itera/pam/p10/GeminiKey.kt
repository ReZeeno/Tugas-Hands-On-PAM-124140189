package com.itera.pam.p10

/**
 * Kunci API dibaca dari penyimpanan aman per platform:
 * - Android: BuildConfig (diisi Gradle dari local.properties)
 * - Desktop: environment variable GEMINI_API_KEY
 * - iOS: kosong untuk tugas ini
 */
expect fun geminiApiKey(): String