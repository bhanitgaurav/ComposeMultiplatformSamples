package com.bhanit.sample.loginexample.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bhanit.sample.loginexample.domain.model.User
import com.bhanit.sample.loginexample.domain.usecase.SaveUserUseCase
import com.bhanit.sample.loginexample.domain.usecase.ValidateInputUseCase
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RegisterViewModel(
    private val saveUserUseCase: SaveUserUseCase,
    private val validateInputUseCase: ValidateInputUseCase
) : ViewModel() {

    private val _registerState = MutableStateFlow<RegisterState>(RegisterState.Idle)
    val registerState: StateFlow<RegisterState> = _registerState.asStateFlow()

    fun register(username: String, password: String) {
        if (!validateInputUseCase.validateUsername(username)) {
            _registerState.value = RegisterState.Error("Username too short")
            return
        }
        if (!validateInputUseCase.validatePassword(password)) {
            _registerState.value = RegisterState.Error("Password too short")
            return
        }

        viewModelScope.launch {
            _registerState.value = RegisterState.Loading
            saveUserUseCase(User(username, password))
            _registerState.value = RegisterState.Success
        }
    }
}

sealed class RegisterState {
    data object Idle : RegisterState()
    data object Loading : RegisterState()
    data object Success : RegisterState()
    data class Error(val message: String) : RegisterState()
}
