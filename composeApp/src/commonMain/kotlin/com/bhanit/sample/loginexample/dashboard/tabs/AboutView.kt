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

package com.bhanit.sample.loginexample.dashboard.tabs

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bhanit.sample.loginexample.util.StatusBarManager
import com.multiplatform.webview.web.WebView
import com.multiplatform.webview.web.rememberWebViewState

@Composable
fun AboutView() {
    StatusBarManager(visible = false)
    val state = rememberWebViewState("https://bhanit.com")
    
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        WebView(
            state = state,
            modifier = Modifier.fillMaxSize()
        )
    }
}
