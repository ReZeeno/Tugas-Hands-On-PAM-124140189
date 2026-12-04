package com.itera.pam.p5

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.itera.pam.p5.db.DriverFactory
import com.itera.pam.p5.db.LaporKampusDb

fun main() = application {
    val database = LaporKampusDb(DriverFactory().createDriver())
    Window(onCloseRequest = ::exitApplication, title = "Hands-on Pertemuan 7 — Offline-first") {
        App(database)
    }
}
