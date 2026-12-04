package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.util.Properties

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        // Tantangan: pakai berkas `catatan.db` supaya data bertahan setelah
        // aplikasi desktop ditutup. Schema diberikan sebagai parameter agar
        // tabel dibuat otomatis kalau berkasnya belum ada.
        return JdbcSqliteDriver("jdbc:sqlite:catatan.db", Properties(), AppDatabase.Schema)
    }
}
