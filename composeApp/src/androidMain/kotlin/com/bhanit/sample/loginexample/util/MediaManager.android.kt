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

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext

class AndroidMediaManager(
    private val cameraLauncher: (Unit) -> Unit,
    private val singlePickerLauncher: () -> Unit,
    private val multiplePickerLauncher: () -> Unit,
) : MediaManager {

    // We need to store the callback to call it when the launcher returns
    var onCameraResultAction: ((ImageBitmap?) -> Unit)? = null
    var onPickImageResultAction: ((ImageBitmap?) -> Unit)? = null
    var onPickMultipleImagesResultAction: ((List<ImageBitmap>) -> Unit)? = null

    override fun launchCamera(onResult: (ImageBitmap?) -> Unit) {
        onCameraResultAction = onResult
        cameraLauncher(Unit)
    }

    override fun pickImage(onResult: (ImageBitmap?) -> Unit) {
        onPickImageResultAction = onResult
        singlePickerLauncher()
    }

    override fun pickMultipleImages(onResult: (List<ImageBitmap>) -> Unit) {
        onPickMultipleImagesResultAction = onResult
        multiplePickerLauncher()
    }
}

@Composable
actual fun rememberMediaManager(): MediaManager {
    val context = LocalContext.current

    // We create the manager instance first, but without launchers initially
    // Actually, we can't create circular dependency easily like this.
    // Better pattern: Create the manager, then reference it inside the launcher callbacks? 
    // Or simpler: The manager holds mutable vars for the callbacks.

    val manager = remember {
        AndroidMediaManager(
            cameraLauncher = {},
            singlePickerLauncher = {},
            multiplePickerLauncher = {}
        )
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        manager.onCameraResultAction?.invoke(bitmap?.asImageBitmap())
    }

    val singlePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            manager.onPickImageResultAction?.invoke(decodeSampledBitmapFromUri(context, uri))
        } else {
            manager.onPickImageResultAction?.invoke(null)
        }
    }

    val multiplePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia()
    ) { uris ->
        val bitmaps = uris.mapNotNull { uri ->
            decodeSampledBitmapFromUri(context, uri)
        }
        manager.onPickMultipleImagesResultAction?.invoke(bitmaps)
    }

    val actualManager = remember(manager) {
        object : MediaManager {
            override fun launchCamera(onResult: (ImageBitmap?) -> Unit) {
                manager.onCameraResultAction = onResult
                cameraLauncher.launch(null)
            }

            override fun pickImage(onResult: (ImageBitmap?) -> Unit) {
                manager.onPickImageResultAction = onResult
                singlePickerLauncher.launch(
                    androidx.activity.result.PickVisualMediaRequest(
                        ActivityResultContracts.PickVisualMedia.ImageOnly
                    )
                )
            }

            override fun pickMultipleImages(onResult: (List<ImageBitmap>) -> Unit) {
                manager.onPickMultipleImagesResultAction = onResult
                multiplePickerLauncher.launch(
                    androidx.activity.result.PickVisualMediaRequest(
                        ActivityResultContracts.PickVisualMedia.ImageOnly
                    )
                )
            }
        }
    }

    return actualManager
}

private fun decodeSampledBitmapFromUri(
    context: android.content.Context,
    uri: android.net.Uri,
    reqWidth: Int = 1024,
    reqHeight: Int = 1024,
): ImageBitmap? {
    return try {
        val contentResolver = context.contentResolver

        // First decode with inJustDecodeBounds=true to check dimensions
        val options = android.graphics.BitmapFactory.Options().apply {
            inJustDecodeBounds = true
        }
        contentResolver.openInputStream(uri)?.use { stream ->
            android.graphics.BitmapFactory.decodeStream(stream, null, options)
        }

        // Calculate inSampleSize
        options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight)

        // Decode bitmap with inSampleSize set
        options.inJustDecodeBounds = false
        contentResolver.openInputStream(uri)?.use { stream ->
            android.graphics.BitmapFactory.decodeStream(stream, null, options)?.asImageBitmap()
        }
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

private fun calculateInSampleSize(
    options: android.graphics.BitmapFactory.Options,
    reqWidth: Int,
    reqHeight: Int,
): Int {
    // Raw height and width of image
    val (height: Int, width: Int) = options.run { outHeight to outWidth }
    var inSampleSize = 1

    if (height > reqHeight || width > reqWidth) {
        val halfHeight: Int = height / 2
        val halfWidth: Int = width / 2

        // Calculate the largest inSampleSize value that is a power of 2 and keeps both
        // height and width larger than the requested height and width.
        while (halfHeight / inSampleSize >= reqHeight && halfWidth / inSampleSize >= reqWidth) {
            inSampleSize *= 2
        }
    }

    return inSampleSize
}
