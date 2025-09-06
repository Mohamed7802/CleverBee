package com.mabdelhafz.cleverbee

import androidx.compose.ui.window.ComposeUIViewController

import androidx.compose.ui.window.ComposeUIViewController
import com.mabdelhafz.cleverbee.di.initializeKoin

fun MainViewController() = ComposeUIViewController(
    configure = { initializeKoin() }
) { App() }