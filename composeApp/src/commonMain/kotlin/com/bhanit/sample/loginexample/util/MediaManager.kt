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
import androidx.compose.ui.graphics.ImageBitmap

interface MediaManager {
    fun launchCamera(onResult: (ImageBitmap?) -> Unit)
    fun pickImage(onResult: (ImageBitmap?) -> Unit)
    fun pickMultipleImages(onResult: (List<ImageBitmap>) -> Unit)
}

@Composable
expect fun rememberMediaManager(): MediaManager
