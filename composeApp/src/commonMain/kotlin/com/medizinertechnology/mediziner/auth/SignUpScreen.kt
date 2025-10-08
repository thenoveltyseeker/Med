package com.medizinertechnology.mediziner.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.ModalBottomSheetLayout
import androidx.compose.material.ModalBottomSheetValue
import androidx.compose.material.rememberModalBottomSheetState
import androidx.compose.material3.Button
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.medizinertechnology.mediziner.atoms.components.LabelText
import com.medizinertechnology.mediziner.atoms.components.PrimaryButton
import com.medizinertechnology.mediziner.atoms.components.TextField
import com.medizinertechnology.mediziner.atoms.theme.headerColor
import com.medizinertechnology.mediziner.atoms.theme.textInputLabelDefault
import com.medizinertechnology.mediziner.atoms.theme.textSecondary
import kotlinx.coroutines.launch
import mediziner.composeapp.generated.resources.Res
import mediziner.composeapp.generated.resources.mediziner_logo_small
import mediziner.composeapp.generated.resources.welcome_background
import org.jetbrains.compose.resources.painterResource

@ExperimentalMaterialApi
@Composable
fun SignUpScreen(
    signUpViewModel: SignUpViewModel = viewModel { SignUpViewModel() },
    onSignUpClick: (String) -> Unit,
    onLoginClick: (String?) -> Unit,
) {
    val showProgress = remember {
        mutableStateOf(false)
    }
    val state = signUpViewModel.uiState.collectAsState()

    val event = signUpViewModel.uiEvents.collectAsState(null)

    when (val result = event.value) {
        is Event.SignUpSuccess -> {
            onSignUpClick(result.otpId)
        }

        else -> {}
    }
    val snackbarHostState = remember { SnackbarHostState() }

    when (val result = state.value) {
        UiState.Loading -> {
            showProgress.value = true
        }

        is UiState.Error -> {
            showProgress.value = false
            BottomSheetExample()
            LaunchedEffect(Unit) {
                snackbarHostState.showSnackbar(message = result.message)
            }
        }

        is UiState.Default -> {
            showProgress.value = false
        }
    }

    val scrollState = rememberScrollState()

    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        WelcomeImage()

        Box(
            Modifier.fillMaxSize().padding(start = 48.dp, end = 32.dp).weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.verticalScroll(state = scrollState, enabled = true)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val name = remember {
                    mutableStateOf("")
                }
                val email = remember {
                    mutableStateOf("")
                }
                val phoneNumber = remember {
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

                Spacer(Modifier.size(4.dp))
                Text(
                    text = "Sign up",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.W700,
                    color = headerColor,
                    modifier = Modifier.padding(top = 16.dp)
                )
                Text(
                    text = "Hi, Let's Join with us",
                    fontSize = 14.sp,
                    color = textSecondary,
                    fontWeight = FontWeight.W400
                )

                Spacer(Modifier.size(4.dp))

                val isValidName = mutableStateOf(true)
                TextField(
                    value = name.value,
                    onValueChange = { newValue ->
                        val regex = "^[A-Za-z]+(?:\\s[A-Za-z]+)*$".toRegex()
                        isValidName.value = regex.matches(newValue) || newValue.isEmpty()
                        name.value = newValue
                    },
                    isError = isValidName.value,
                    singleLine = true,
                    label = "Name",
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    keyboardActions = KeyboardActions(onNext = {
                        localFocusManager.moveFocus(FocusDirection.Down)
                    })
                )

                TextField(
                    value = email.value,
                    onValueChange = { newValue ->
                        email.value = newValue
                    },
                    singleLine = true,
                    label = "Email",
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    keyboardActions = KeyboardActions(onNext = {
                        localFocusManager.moveFocus(FocusDirection.Down)
                    })
                )
                Column(Modifier.fillMaxWidth()) {
                    LabelText("MobileNumber")
                    Spacer(Modifier.size(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            "+91 (IND)",
                            color = textInputLabelDefault,
                            modifier = Modifier.height(56.dp).border(
                                BorderStroke(1.dp, textInputLabelDefault), RoundedCornerShape(8.dp)
                            ).wrapContentHeight(align = Alignment.CenterVertically).padding(8.dp),
                            textAlign = TextAlign.Center,
                        )
                        Spacer(Modifier.size(8.dp))
                        TextField(
                            value = phoneNumber.value,
                            onValueChange = { newValue ->
                                phoneNumber.value = newValue
                            },
                            modifier = Modifier.weight(1f),
                            placeholder = "Mobile Number",
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            keyboardActions = KeyboardActions(onNext = {
                                localFocusManager.moveFocus(FocusDirection.Down)
                            })
                        )
                    }
                }
                TextField(
                    value = password.value,
                    onValueChange = { newValue ->
                        password.value = newValue
                    },
                    label = "Create Password",
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardActions = KeyboardActions(onDone = {
                        localFocusManager.clearFocus()
                        keyboardController?.hide()
                    })
                )

                Text("By signing up , I agree terms")
                PrimaryButton(
                    onClick = {
                        signUpViewModel.onIntention(
                            Intention.SignUp(
                                name = name.value,
                                email = email.value,
                                phoneNumber = phoneNumber.value,
                                password = password.value
                            )
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = "Continue",
                    enabled = email.value.isNotEmpty() && password.value.isNotEmpty(),
                    showProgress = showProgress.value
                )
                Spacer(Modifier.size(4.dp))

                Text(text = "Already have an account? Sign in", modifier = Modifier.clickable {
                    onLoginClick.invoke(email.value.takeIf { it.isNotEmpty() })
                })
            }
        }
    }
}

@ExperimentalMaterialApi
@Composable
fun BottomSheetExample() {
    val bottomSheetState = rememberModalBottomSheetState(ModalBottomSheetValue.Hidden)
    val coroutineScope = rememberCoroutineScope()
    val scrollState = rememberScrollState()

    ModalBottomSheetLayout(
        sheetState = bottomSheetState,
        sheetShape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        sheetContent = {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                items(40) { index ->
                    Text(
                        text = "Item $index",
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
                item {
                    Button(
                        onClick = {
                            coroutineScope.launch {
                                bottomSheetState.hide()
                            }
                        }
                    ) {
                        Text("Hide")
                    }
                }
            }
        }
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    coroutineScope.launch {
                        bottomSheetState.show()
                    }
                }
            ) {
                Text("Show Bottom Sheet")
            }
        }
    }
}

@Composable
fun RowScope.WelcomeImage() {
    Image(
        painterResource(Res.drawable.welcome_background),
        null,
        contentScale = ContentScale.Crop,
        modifier = Modifier.weight(1f).fillMaxSize().clip(RoundedCornerShape(8.dp))
    )
}