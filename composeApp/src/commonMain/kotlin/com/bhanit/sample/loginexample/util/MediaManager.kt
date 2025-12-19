package com.bhanit.sample.loginexample.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap

interface MediaManager {
    fun launchCamera(onResult: (ImageBitmap?) -> Unit)
    fun pickImage(onResult: (ImageBitmap?) -> Unit)
    fun pickMultipleImages(onResult: (List<ImageBitmap>) -> Unit)
}

@Composable
expect fun rememberMediaManager(): MediaManager
