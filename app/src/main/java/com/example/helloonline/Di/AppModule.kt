package com.example.helloonline.Di

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.helloonline.Connect.ConnectViewModel
import com.example.helloonline.VideoCallingApp
import com.example.helloonline.video.VideoCallViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    factory {
        val app = androidContext().applicationContext as VideoCallingApp
        app.client
    }

    viewModelOf(::ConnectViewModel)
    viewModelOf(::VideoCallViewModel)
}