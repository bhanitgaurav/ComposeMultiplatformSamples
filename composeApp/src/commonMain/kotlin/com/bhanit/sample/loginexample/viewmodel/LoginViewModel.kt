/*
 * Implemented by Bhanit Gaurav
 * Date: 20 Dec 2025
 *
 * This file is part of a learning and experimental project.
 * It was written to explore concepts, patterns, and APIs
 * through hands-on practice and personal experimentation.
 *
 * Website: https://bhanit.com
 * GitHub: https://github.com/bhanitgaurav
 * Medium: https://medium.com/@bhanitgaurav 
 */

package com.bhanit.sample.loginexample.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bhanit.sample.loginexample.domain.usecase.ClearUserUseCase
import com.bhanit.sample.loginexample.domain.usecase.GetUserUseCase
import com.bhanit.sample.loginexample.domain.usecase.ValidateInputUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LoginViewModel(
    private val getUserUseCase: GetUserUseCase,
    private val clearUserUseCase: ClearUserUseCase,
    private val validateInputUseCase: ValidateInputUseCase
) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    val isBiometricEnabled: StateFlow<Boolean> = getUserUseCase.isBiometricEnabled()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun login(usernameInput: String, passwordInput: String) {
        val trimmedUsername = usernameInput.trim()
        val trimmedPassword = passwordInput.trim()

        if (!validateInputUseCase.validateUsername(trimmedUsername) || !validateInputUseCase.validatePassword(
                trimmedPassword
            )
        ) {
            _loginState.value = LoginState.Error("Invalid Input")
            return
        }

        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            val savedUser = getUserUseCase().first()

            if (savedUser == null) {
                _loginState.value = LoginState.Error("No user registered on this device")
            } else if (savedUser.username != trimmedUsername) {
                _loginState.value = LoginState.Error("User not found")
            } else if (savedUser.password != trimmedPassword) {
                _loginState.value = LoginState.Error("Invalid Password")
            } else {
                _loginState.value = LoginState.Success(savedUser.username)
            }
        }
    }

    fun switchUser() {
        viewModelScope.launch {
            clearUserUseCase()
            _loginState.value = LoginState.Logout
        }
    }

    fun onBiometricLoginSuccess() {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            val savedUser = getUserUseCase().first()
            if (savedUser != null) {
                _loginState.value = LoginState.Success(savedUser.username)
            } else {
                _loginState.value = LoginState.Error("No user found")
            }
        }
    }
    
    fun resetState() {
         _loginState.value = LoginState.Idle
    }
}

sealed class LoginState {
    data object Idle : LoginState()
    data object Loading : LoginState()
    data class Success(val username: String) : LoginState()
    data class Error(val message: String) : LoginState()
    data object Logout : LoginState()
}
