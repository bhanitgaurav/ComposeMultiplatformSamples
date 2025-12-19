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
import com.bhanit.sample.loginexample.domain.model.User
import com.bhanit.sample.loginexample.domain.usecase.SaveUserUseCase
import com.bhanit.sample.loginexample.domain.usecase.ValidateInputUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val saveUserUseCase: SaveUserUseCase,
    private val validateInputUseCase: ValidateInputUseCase
) : ViewModel() {

    private val _registerState = MutableStateFlow<RegisterState>(RegisterState.Idle)
    val registerState: StateFlow<RegisterState> = _registerState.asStateFlow()

    fun register(username: String, password: String, confirmPassword: String) {
        val trimmedUsername = username.trim()
        val trimmedPassword = password.trim()
        val trimmedConfirmPassword = confirmPassword.trim()

        if (!validateInputUseCase.validateUsername(trimmedUsername)) {
            _registerState.value = RegisterState.Error("Username too short (min 3 chars)")
            return
        }
        if (!validateInputUseCase.validatePassword(trimmedPassword)) {
            _registerState.value = RegisterState.Error("Password too short (min 6 chars)")
            return
        }
        if (trimmedPassword != trimmedConfirmPassword) {
            _registerState.value = RegisterState.Error("Passwords do not match")
            return
        }

        viewModelScope.launch {
            _registerState.value = RegisterState.Loading
            saveUserUseCase(User(trimmedUsername, trimmedPassword))
            _registerState.value = RegisterState.Success(trimmedUsername)
        }
    }
}

sealed class RegisterState {
    data object Idle : RegisterState()
    data object Loading : RegisterState()
    data class Success(val username: String) : RegisterState()
    data class Error(val message: String) : RegisterState()
}
