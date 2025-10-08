package com.medizinertechnology.mediziner.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.medizinertechnology.mediziner.authentication.data.AuthenticationRepository
import com.medizinertechnology.mediziner.authentication.data.AuthenticationRepositoryImpl
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VerifyOtpViewModel(
    private val authRepo: AuthenticationRepository = AuthenticationRepositoryImpl()
) : ViewModel() {

    private var _uiState = MutableStateFlow<VerifyOtpScreenState>(VerifyOtpScreenState.Default)
    val uiState: StateFlow<VerifyOtpScreenState> = _uiState
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = VerifyOtpScreenState.Default
        )

    val uiEvents = MutableSharedFlow<Event>(
        replay = 0,
        extraBufferCapacity = 1,
        BufferOverflow.DROP_OLDEST
    )

    fun onIntention(intention: VerifyOtpIntention) {
        when (intention) {
            is VerifyOtpIntention.VerifyOtp -> {
                viewModelScope.launch {
                    _uiState.emit(VerifyOtpScreenState.Loading)
                    val result = authRepo.verifyOtp(
                        intention.otpId,
                        intention.otp
                    )
                    if (result.isSuccess) {
                        result.getOrNull()?.let {
                            if (it) {
                                _uiState.emit(VerifyOtpScreenState.Default)
                                uiEvents.emit(VerifyOtpScreenEvent.VerificationSuccess)
                            } else {
                                _uiState.emit(VerifyOtpScreenState.Error)
                            }
                        } ?: _uiState.emit(VerifyOtpScreenState.Error)
                    } else {
                        _uiState.emit(VerifyOtpScreenState.Error)
                    }
                }
            }
        }
    }
}

sealed interface VerifyOtpIntention {
    data class VerifyOtp(
        val otpId: String,
        val otp: String
    ) : VerifyOtpIntention
}

sealed interface VerifyOtpScreenState {
    data object Default : VerifyOtpScreenState
    data object Loading : VerifyOtpScreenState
    data object Error : VerifyOtpScreenState
}

sealed interface VerifyOtpScreenEvent {
    data object VerificationSuccess : Event
}