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

class LoginViewModel(
    private val authRepo: AuthenticationRepository = AuthenticationRepositoryImpl()
) : ViewModel() {

    private var _uiState = MutableStateFlow<LoginScreenState>(LoginScreenState.Default)
    val uiState: StateFlow<LoginScreenState> = _uiState
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = LoginScreenState.Default
        )

    val uiEvents = MutableSharedFlow<Event>(
        replay = 0,
        extraBufferCapacity = 1,
        BufferOverflow.DROP_OLDEST
    )

    fun onIntention(intention: LoginIntention) {
        when (intention) {
            is LoginIntention.Login -> {
                viewModelScope.launch {
                    _uiState.emit(LoginScreenState.Loading)
                    val result = authRepo.login(
                        intention.email,
                        intention.password
                    )
                    if (result.isSuccess) {
                        result.getOrNull()?.let {
                            if (it) {
                                _uiState.emit(LoginScreenState.Default)
                                uiEvents.emit(LoginScreenEvent.VerificationSuccess)
                            } else {
                                _uiState.emit(LoginScreenState.Error)
                            }
                        } ?: _uiState.emit(LoginScreenState.Error)
                    } else {
                        _uiState.emit(LoginScreenState.Error)
                    }
                }
            }
        }
    }
}

sealed interface LoginIntention {
    data class Login(
        val email: String,
        val password: String
    ) : LoginIntention
}

sealed interface LoginScreenState {
    data object Default : LoginScreenState
    data object Loading : LoginScreenState
    data object Error : LoginScreenState
}

sealed interface LoginScreenEvent {
    data object VerificationSuccess : Event
}