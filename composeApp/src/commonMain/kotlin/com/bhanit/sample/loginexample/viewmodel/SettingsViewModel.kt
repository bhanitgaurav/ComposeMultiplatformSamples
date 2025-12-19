package com.bhanit.sample.loginexample.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bhanit.sample.loginexample.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val userRepository: UserRepository,
) : ViewModel() {

    val isBiometricEnabled: StateFlow<Boolean> = userRepository.isBiometricEnabled()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    private val _changePasswordState =
        MutableStateFlow<ChangePasswordState>(ChangePasswordState.Idle)
    val changePasswordState: StateFlow<ChangePasswordState> = _changePasswordState

    fun toggleBiometric(enabled: Boolean) {
        viewModelScope.launch {
            userRepository.setBiometricEnabled(enabled)
        }
    }

    fun logout() {
        viewModelScope.launch {
            userRepository.clearUser()
        }
    }

    fun changePassword(oldPass: String, newPass: String) {
        viewModelScope.launch {
            _changePasswordState.value = ChangePasswordState.Loading
            val user = userRepository.getUser().first()
            if (user == null) {
                _changePasswordState.value = ChangePasswordState.Error("User not found")
                return@launch
            }

            if (user.password != oldPass) {
                _changePasswordState.value = ChangePasswordState.Error("Incorrect old password")
                return@launch
            }

            val updatedUser = user.copy(password = newPass)
            userRepository.saveUser(updatedUser)
            _changePasswordState.value = ChangePasswordState.Success
        }
    }

    fun resetChangePasswordState() {
        _changePasswordState.value = ChangePasswordState.Idle
    }
}

sealed class ChangePasswordState {
    data object Idle : ChangePasswordState()
    data object Loading : ChangePasswordState()
    data object Success : ChangePasswordState()
    data class Error(val message: String) : ChangePasswordState()
}
