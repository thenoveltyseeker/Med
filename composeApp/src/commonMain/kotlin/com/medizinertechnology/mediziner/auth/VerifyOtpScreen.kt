package com.medizinertechnology.mediziner.auth

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.medizinertechnology.mediziner.atoms.components.PrimaryButton
import com.medizinertechnology.mediziner.atoms.theme.headerColor
import com.medizinertechnology.mediziner.atoms.theme.textButtonPrimaryDefault
import com.medizinertechnology.mediziner.atoms.theme.textSecondary

@ExperimentalComposeUiApi
@Composable
fun VerifyOtpScreen(
    viewModel: VerifyOtpViewModel = viewModel { VerifyOtpViewModel() },
    otpId: String,
    onVerificationComplete: () -> Unit
) {

    val showProgress = remember {
        mutableStateOf(false)
    }
    val state = viewModel.uiState.collectAsState()

    val event = viewModel.uiEvents.collectAsState(null)

    when (event.value) {
        is VerifyOtpScreenEvent.VerificationSuccess -> {
            onVerificationComplete.invoke()
        }

        else -> {}
    }

    when (val result = state.value) {
        VerifyOtpScreenState.Loading -> {
            showProgress.value = true
        }

        VerifyOtpScreenState.Error -> {
            showProgress.value = false

        }

        is VerifyOtpScreenState.Default -> {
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

            Text(
                text = "Verify Your Mobile Number",
                fontSize = 24.sp,
                fontWeight = FontWeight.W700,
                color = headerColor,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = "We've sent a verification code to your mobile. \n" +
                        "Enter it below to proceed.",
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                color = textSecondary,
                fontWeight = FontWeight.W400
            )
            val otp = remember {
                mutableStateOf("")
            }

            OtpInputField(
                otp = otp,
                count = 4,
                textColor = textButtonPrimaryDefault,
                otpBoxModifier = Modifier.padding(8.dp)
                    .border(2.pxToDp(), Color(0xFFE6E8EA), shape = RoundedCornerShape(12.pxToDp()))
            )

            PrimaryButton(
                onClick = {
                    viewModel.onIntention(VerifyOtpIntention.VerifyOtp(otpId, otp.value))
                },
                label = "Continue",
                modifier = Modifier.fillMaxWidth(),
                enabled = otp.value.isNotEmpty() && otp.value.length == 4,
                showProgress = showProgress.value
            )
        }

    }
}

