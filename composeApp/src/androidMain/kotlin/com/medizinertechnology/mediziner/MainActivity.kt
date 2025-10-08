package com.medizinertechnology.mediziner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.medizinertechnology.mediziner.atoms.components.TextField
import com.medizinertechnology.mediziner.atoms.theme.MedizinerAppTheme
import com.medizinertechnology.mediziner.auth.BottomSheetExample

@ExperimentalMaterialApi
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BottomSheetExample()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppAndroidPreview() {
//    App()
    MedizinerAppTheme {
        TextField(
            label = "Test",
            value = "",
            onValueChange = { }
        )
    }
}