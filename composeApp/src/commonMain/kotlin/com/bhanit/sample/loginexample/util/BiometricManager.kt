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

expect class BiometricManager(context: Any?) {
    fun canAuthenticate(): Boolean
    suspend fun authenticate(): Result<Boolean>
}

@Composable
expect fun rememberBiometricManager(): BiometricManager
