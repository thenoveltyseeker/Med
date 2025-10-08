package com.medizinertechnology.mediziner.atoms.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.medizinertechnology.mediziner.atoms.theme.borderInputColorActive
import com.medizinertechnology.mediziner.atoms.theme.textInputLabelDefault
import java.lang.Error

@Composable
fun TextField(
    value: String,
    modifier: Modifier = Modifier.fillMaxWidth(),
    label: String? = null,
    placeholder: String? = null,
    singleLine: Boolean = true,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    isError: Boolean = false,
    onValueChange: (String) -> Unit
) {
        Column(modifier = modifier) {
            label?.let {
                LabelText(label)
                Spacer(Modifier.size(6.dp))
            }
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                label = null,
                singleLine = singleLine,
                enabled = enabled,
                readOnly = readOnly,
                isError = isError,
                keyboardActions = keyboardActions,
                keyboardOptions = keyboardOptions,
                visualTransformation = visualTransformation,
                placeholder = placeholder?.let { { Text(it) } },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp), // Rounded corners
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = borderInputColorActive,
                    unfocusedBorderColor = textInputLabelDefault,
                    unfocusedLabelColor = textInputLabelDefault,
                    cursorColor = borderInputColorActive,
                    errorTextColor = Color.Red,
                    errorBorderColor = Color.Red,
                    focusedLabelColor = Color.Gray // Gray label on focus
                )
            )
        }
}

@Composable
fun LabelText(label: String) {
    Text(label)
}