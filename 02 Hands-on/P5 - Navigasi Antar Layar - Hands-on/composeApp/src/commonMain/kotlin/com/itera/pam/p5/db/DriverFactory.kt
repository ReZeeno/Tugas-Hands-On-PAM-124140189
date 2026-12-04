package com.itera.pam.p5.db

import app.cash.sqldelight.db.SqlDriver

// expect/actual: janji di commonMain, ditepati per platform.
// - androidMain -> AndroidSqliteDriver (butuh Context)
// - iosMain     -> NativeSqliteDriver
// - desktopMain -> JdbcSqliteDriver (berkas laporkampus.db)
expect class DriverFactory {
    fun createDriver(): SqlDriver
}
