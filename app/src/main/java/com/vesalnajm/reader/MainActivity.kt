package com.vesalnajm.reader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.vesalnajm.reader.pdfium.UnavailablePdfEngine
import com.vesalnajm.reader.storage.MemoryLibrary
import com.vesalnajm.reader.ui.nav.AppNav
import com.vesalnajm.reader.ui.theme.ReaderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val library = MemoryLibrary()
        val engine = UnavailablePdfEngine()
        setContent {
            ReaderTheme {
                AppNav(library = library, engineReady = engine.ready)
            }
        }
    }
}
