package com.mabdelhafz.cleverbee.di

import com.mabdelhafz.cleverbee.domain.AudioPlayer
import org.koin.dsl.module

actual val targetModule = module {
    single<AudioPlayer> { AudioPlayer() }
}