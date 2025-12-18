package com.bhanit.sample.loginexample

import App
import androidx.compose.ui.window.ComposeUIViewController
import com.bhanit.sample.loginexample.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }