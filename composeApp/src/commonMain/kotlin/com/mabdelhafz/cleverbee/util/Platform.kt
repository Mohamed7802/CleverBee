package com.mabdelhafz.cleverbee.util

enum class Platform {
    Android,
    Desktop,
    Web,
    iOS

}

expect fun getPlatform(): Platform