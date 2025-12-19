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

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ObjCObjectVar
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.coroutines.suspendCancellableCoroutine
import platform.Foundation.NSError
import platform.LocalAuthentication.LAContext
import platform.LocalAuthentication.LAPolicyDeviceOwnerAuthentication
import kotlin.coroutines.resume

actual class BiometricManager actual constructor(private val context: Any?) {

    @OptIn(ExperimentalForeignApi::class)
    actual fun canAuthenticate(): Boolean {
        val laContext = LAContext()
        memScoped {
            val error = alloc<ObjCObjectVar<NSError?>>()
            return laContext.canEvaluatePolicy(LAPolicyDeviceOwnerAuthentication, error.ptr)
        }
    }

    @OptIn(ExperimentalForeignApi::class)
    actual suspend fun authenticate(): Result<Boolean> {
        val laContext = LAContext()
        return suspendCancellableCoroutine { continuation ->
            laContext.evaluatePolicy(
                LAPolicyDeviceOwnerAuthentication,
                localizedReason = "Log in with FaceID/TouchID"
            ) { success, error ->
                if (success) {
                    continuation.resume(Result.success(true))
                } else {
                    val msg = error?.localizedDescription ?: "Authentication failed"
                    continuation.resume(Result.failure(Exception(msg)))
                }
            }
        }
    }
}

@Composable
actual fun rememberBiometricManager(): BiometricManager {
    return remember { BiometricManager(null) }
}
