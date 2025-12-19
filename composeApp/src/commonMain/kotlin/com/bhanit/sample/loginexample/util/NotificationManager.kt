package com.bhanit.sample.loginexample.util

import androidx.compose.runtime.Composable

interface NotificationManager {
    fun show(title: String, message: String)
}

@Composable
expect fun rememberNotificationManager(): NotificationManager
