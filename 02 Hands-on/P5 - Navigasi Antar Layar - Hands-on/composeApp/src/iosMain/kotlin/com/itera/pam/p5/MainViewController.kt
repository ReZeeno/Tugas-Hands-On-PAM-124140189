package com.itera.pam.p5

import androidx.compose.ui.window.ComposeUIViewController
import com.itera.pam.p5.db.DriverFactory
import com.itera.pam.p5.db.LaporKampusDb

fun MainViewController() = ComposeUIViewController {
    val database = LaporKampusDb(DriverFactory().createDriver())
    App(database)
}
