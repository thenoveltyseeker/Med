package com.medizinertechnology.mediziner

import androidx.compose.runtime.Composable
import com.medizinertechnology.mediziner.atoms.theme.MedizinerAppTheme
import com.medizinertechnology.mediziner.navigation.MedizinerMainNavGraph
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MedizinerAppTheme {
        MedizinerMainNavGraph()
    }
}