package com.bhanit.sample.loginexample.data.util

import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

object EncryptionHelper {
    // NOTE: In a real production app, use platform-specific Keystore/Keychain.
    // This is a simple encoding for demonstration purposes.
    @OptIn(ExperimentalEncodingApi::class)
    fun encrypt(input: String): String {
        return Base64.encode(input.encodeToByteArray())
    }

    @OptIn(ExperimentalEncodingApi::class)
    fun decrypt(input: String): String {
        return try {
            Base64.decode(input).decodeToString()
        } catch (e: Exception) {
            input
        }
    }
}
