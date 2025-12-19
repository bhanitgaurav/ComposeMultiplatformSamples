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

    val themeMode: StateFlow<String> = userRepository.getThemeMode()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "LIGHT")

    val primaryColor: StateFlow<Long> = userRepository.getPrimaryColor()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0xFF6200EE)

    val secondaryColor: StateFlow<Long> = userRepository.getSecondaryColor()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0xFF03DAC6)

    val tertiaryColor: StateFlow<Long> = userRepository.getTertiaryColor()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0xFF3700B3)

    val fontFamily: StateFlow<String> = userRepository.getFontFamily()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "Default")

    private val _changePasswordState =
        MutableStateFlow<ChangePasswordState>(ChangePasswordState.Idle)
    val changePasswordState: StateFlow<ChangePasswordState> = _changePasswordState

    fun toggleBiometric(enabled: Boolean) {
        viewModelScope.launch {
            userRepository.setBiometricEnabled(enabled)
        }
    }

    fun setThemeMode(mode: String) {
        viewModelScope.launch {
            userRepository.setThemeMode(mode)
        }
    }

    fun setPrimaryColor(color: Long) {
        viewModelScope.launch {
            userRepository.setPrimaryColor(color)
        }
    }

    fun setSecondaryColor(color: Long) {
        viewModelScope.launch {
            userRepository.setSecondaryColor(color)
        }
    }

    fun setTertiaryColor(color: Long) {
        viewModelScope.launch {
            userRepository.setTertiaryColor(color)
        }
    }

    fun setFontFamily(font: String) {
        viewModelScope.launch {
            userRepository.setFontFamily(font)
        }
    }

    fun logout() {
        viewModelScope.launch {
            // userRepository.clearUser() // User requested to keep data on logout
            // Just simulate logout delay or action if needed, or do nothing.
            _changePasswordState.value = ChangePasswordState.Idle
        }
    }

    fun changePassword(oldPass: String, newPass: String) {
        val trimmedOldPass = oldPass.trim()
        val trimmedNewPass = newPass.trim()

        viewModelScope.launch {
            _changePasswordState.value = ChangePasswordState.Loading
            val user = userRepository.getUser().first()
            if (user == null) {
                _changePasswordState.value = ChangePasswordState.Error("User not found")
                return@launch
            }

            if (user.password != trimmedOldPass) {
                _changePasswordState.value = ChangePasswordState.Error("Incorrect old password")
                return@launch
            }

            val updatedUser = user.copy(password = trimmedNewPass)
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
