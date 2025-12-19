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
