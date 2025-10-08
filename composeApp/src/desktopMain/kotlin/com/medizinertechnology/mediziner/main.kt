package com.medizinertechnology.mediziner

import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.medizinertechnology.mediziner.auth.BottomSheetExample

@ExperimentalMaterialApi
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Mediziner",
    ) {
        BottomSheetExample()
//        App()
    }
}