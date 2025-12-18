package com.bhanit.sample.loginexample.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

actual fun formatDate(epochMillis: Long): String {
    val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    return formatter.format(Date(epochMillis))
}
