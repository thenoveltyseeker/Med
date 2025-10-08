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

class SignUpViewModel(
    private val authRepo: AuthenticationRepository = AuthenticationRepositoryImpl()
) : ViewModel() {

    private var _uiState = MutableStateFlow<UiState>(UiState.Default)
    val uiState: StateFlow<UiState> = _uiState
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UiState.Default
        )

    val uiEvents = MutableSharedFlow<Event>(
        replay = 0,
        extraBufferCapacity = 1,
        BufferOverflow.DROP_OLDEST
    )

    fun onIntention(intention: Intention) {
        when (intention) {
            is Intention.SignUp -> {
                viewModelScope.launch {
                    _uiState.emit(UiState.Loading)
                    val result = authRepo.signup(
                        intention.name,
                        intention.email,
                        intention.phoneNumber,
                        intention.password
                    )
                    if (result.isSuccess) {
                        result.getOrNull()?.let {
                            _uiState.emit(UiState.Default)
                            uiEvents.emit(Event.SignUpSuccess(it))
                        }
                    } else {
                        _uiState.emit(UiState.Error(result.exceptionOrNull()?.message ?: "Something went wrong"))
                    }
                }
            }
        }
    }
}

sealed interface Intention {
    data class SignUp(
        val name: String,
        val email: String,
        val phoneNumber: String,
        val password: String
    ) : Intention
}

sealed interface UiState {
    data object Default : UiState
    data object Loading : UiState
    data class Error(val message : String) : UiState
}

sealed interface Event {
    data class SignUpSuccess(val otpId: String) : Event
}