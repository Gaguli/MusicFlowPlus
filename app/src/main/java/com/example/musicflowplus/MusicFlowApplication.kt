package com.example.musicflowplus

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import com.example.musicflowplus.di.ServiceLocator

@HiltAndroidApp
class MusicFlowApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        ServiceLocator.initialize(this)
    }
}
