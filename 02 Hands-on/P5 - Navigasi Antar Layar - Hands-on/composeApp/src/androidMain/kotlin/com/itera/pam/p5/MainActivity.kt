package com.itera.pam.p5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.itera.pam.p5.db.DriverFactory
import com.itera.pam.p5.db.LaporKampusDb

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val database = LaporKampusDb(DriverFactory(applicationContext).createDriver())
        setContent {
            App(database)
        }
    }
}
