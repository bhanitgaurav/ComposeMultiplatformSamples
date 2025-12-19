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

package com.bhanit.sample.loginexample.util

import android.os.Build
import androidx.biometric.BiometricPrompt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import androidx.biometric.BiometricManager as AndroidBiometricManager

actual class BiometricManager actual constructor(private val context: Any?) {

    actual fun canAuthenticate(): Boolean {
        if (context !is FragmentActivity) return false
        val biometricManager = AndroidBiometricManager.from(context)

        val authenticators = if (Build.VERSION.SDK_INT >= 30) {
            AndroidBiometricManager.Authenticators.BIOMETRIC_STRONG or AndroidBiometricManager.Authenticators.DEVICE_CREDENTIAL
        } else {
            AndroidBiometricManager.Authenticators.BIOMETRIC_STRONG
        }
        return biometricManager.canAuthenticate(authenticators) == AndroidBiometricManager.BIOMETRIC_SUCCESS
    }

    actual suspend fun authenticate(): Result<Boolean> {
        if (context !is FragmentActivity) return Result.failure(Exception("Activity required"))

        return suspendCancellableCoroutine { continuation ->
            val executor = ContextCompat.getMainExecutor(context)
            val callback = object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    if (continuation.isActive) continuation.resume(Result.success(true))
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    if (continuation.isActive) continuation.resume(
                        Result.failure(
                            Exception(
                                errString.toString()
                            )
                        )
                    )
                }

                override fun onAuthenticationFailed() {
                    // Biometric is valid but not recognized. Keep listening? 
                    // Usually BiometricPrompt handles retries.
                    // We only resume on final error or success.
                }
            }

            val authenticators = if (Build.VERSION.SDK_INT >= 30) {
                AndroidBiometricManager.Authenticators.BIOMETRIC_STRONG or AndroidBiometricManager.Authenticators.DEVICE_CREDENTIAL
            } else {
                AndroidBiometricManager.Authenticators.BIOMETRIC_STRONG
            }

            val promptInfo = BiometricPrompt.PromptInfo.Builder()
                .setTitle("Biometric Login")
                .setSubtitle("Log in using your biometric credential")
                .setAllowedAuthenticators(authenticators)
                .build()

            val biometricPrompt = BiometricPrompt(context, executor, callback)
            biometricPrompt.authenticate(promptInfo)

            continuation.invokeOnCancellation { biometricPrompt.cancelAuthentication() }
        }
    }
}

@Composable
actual fun rememberBiometricManager(): BiometricManager {
    val context = LocalContext.current
    return remember(context) { BiometricManager(context) }
}
