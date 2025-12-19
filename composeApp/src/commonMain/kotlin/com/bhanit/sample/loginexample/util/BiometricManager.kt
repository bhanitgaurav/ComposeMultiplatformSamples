package com.bhanit.sample.loginexample.util

import androidx.compose.runtime.Composable

expect class BiometricManager(context: Any?) {
    fun canAuthenticate(): Boolean
    suspend fun authenticate(): Result<Boolean>
}

@Composable
expect fun rememberBiometricManager(): BiometricManager
