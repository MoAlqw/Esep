package io.github.moalqw.esep

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Esep",
    ) {
        App()
    }
}
