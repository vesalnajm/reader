package com.vesalnajm.reader.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vesalnajm.reader.storage.Library
import com.vesalnajm.reader.ui.home.HomeScreen
import com.vesalnajm.reader.ui.reader.ReaderScreen

@Composable
fun AppNav(library: Library, engineReady: Boolean) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "home") {
        composable("home") {
            HomeScreen(
                books = library.books(),
                onOpenReader = { nav.navigate("reader") },
            )
        }
        composable("reader") {
            ReaderScreen(
                engineReady = engineReady,
                onBack = { nav.popBackStack() },
            )
        }
    }
}
