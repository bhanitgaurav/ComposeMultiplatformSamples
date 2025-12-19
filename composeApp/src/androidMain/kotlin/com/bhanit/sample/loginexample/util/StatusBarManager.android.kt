package com.bhanit.sample.loginexample.util

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

@Composable
actual fun StatusBarManager(visible: Boolean) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        val window = (view.context as? Activity)?.window ?: return

        DisposableEffect(visible) {
            val controller = WindowCompat.getInsetsController(window, view)
            if (visible) {
                controller.show(WindowInsetsCompat.Type.statusBars())
            } else {
                controller.hide(WindowInsetsCompat.Type.statusBars())
            }
            onDispose {
                controller.show(WindowInsetsCompat.Type.statusBars())
            }
        }
    }
}
