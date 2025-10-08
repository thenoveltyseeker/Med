package com.medizinertechnology.mediziner.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.medizinertechnology.mediziner.atoms.components.PrimaryButton
import com.medizinertechnology.mediziner.atoms.theme.headerColor
import com.medizinertechnology.mediziner.atoms.theme.textInputLabelDefault
import com.medizinertechnology.mediziner.atoms.theme.textSecondary
import mediziner.composeapp.generated.resources.Res
import mediziner.composeapp.generated.resources.mediziner_logo_small
import org.jetbrains.compose.resources.painterResource

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = viewModel { LoginViewModel() },
    onLoginSuccess: () -> Unit,
    onSignUpClick: () -> Unit,
) {
    val showProgress = remember {
        mutableStateOf(false)
    }
    val state = viewModel.uiState.collectAsState()
    val event = viewModel.uiEvents.collectAsState(null)

    when (event.value) {
        is LoginScreenEvent.VerificationSuccess -> {
            onLoginSuccess.invoke()
        }

        else -> {}
    }

    when (val result = state.value) {
        LoginScreenState.Loading -> {
            showProgress.value = true
        }

        LoginScreenState.Error -> {
            showProgress.value = false

        }

        is LoginScreenState.Default -> {
            showProgress.value = false
        }
    }

    val scrollState = rememberScrollState()
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .fillMaxWidth(fraction = 0.5f)
                .padding(16.dp)
                .verticalScroll(state = scrollState, enabled = true),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val email = remember {
                mutableStateOf("")
            }
            val password = remember {
                mutableStateOf("")
            }

            val localFocusManager = LocalFocusManager.current
            val keyboardController = LocalSoftwareKeyboardController.current

            Image(
                painterResource(Res.drawable.mediziner_logo_small),
                contentDescription = null,
            )

            Text(
                text = "Sign in",
                fontSize = 24.sp,
                fontWeight = FontWeight.W700,
                color = headerColor,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = "Welcome Back! Please Sign In",
                fontSize = 14.sp,
                color = textSecondary,
                fontWeight = FontWeight.W400
            )
            OutlinedTextField(
                value = email.value,
                onValueChange = { newValue ->
                    email.value = newValue
                },
                colors = OutlinedTextFieldDefaults.colors(unfocusedLabelColor = textInputLabelDefault),
                label = { Text("Email Id") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(
                    onNext = { localFocusManager.moveFocus(FocusDirection.Down) }
                ),
                isError = state.value is LoginScreenState.Error,
            )

            OutlinedTextField(
                value = password.value,
                onValueChange = { newValue ->
                    password.value = newValue
                },
                colors = OutlinedTextFieldDefaults.colors(unfocusedLabelColor = textInputLabelDefault),
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Next,
                    keyboardType = KeyboardType.Password
                ),
                keyboardActions = KeyboardActions(
                    onNext = { localFocusManager.moveFocus(FocusDirection.Down) }
                ),
                isError = state.value is LoginScreenState.Error,
            )

            PrimaryButton(
                onClick = {
                    viewModel.onIntention(
                        LoginIntention.Login(
                            email = email.value,
                            password = password.value
                        )
                    )
                },
                label = "Sign in",
                modifier = Modifier.fillMaxWidth(),
                enabled = email.value.isNotEmpty() && password.value.isNotEmpty(),
                showProgress = showProgress.value
            )

            Text(
                text = "Don’t have an account ? Sign up",
                modifier = Modifier.clickable {
                    onSignUpClick.invoke()
                }
            )
        }
    }

}