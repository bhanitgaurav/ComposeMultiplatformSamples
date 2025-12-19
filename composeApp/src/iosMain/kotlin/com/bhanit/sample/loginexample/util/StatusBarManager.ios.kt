package com.bhanit.sample.loginexample.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import platform.UIKit.UIApplication
import platform.UIKit.UIStatusBarAnimation
import platform.UIKit.setStatusBarHidden

@Composable
actual fun StatusBarManager(visible: Boolean) {
    DisposableEffect(visible) {
        UIApplication.sharedApplication.setStatusBarHidden(
            !visible,
            withAnimation = UIStatusBarAnimation.UIStatusBarAnimationSlide
        )
        onDispose {
            UIApplication.sharedApplication.setStatusBarHidden(
                false,
                withAnimation = UIStatusBarAnimation.UIStatusBarAnimationSlide
            )
        }
    }
}
