package com.example.a2laureats

import android.app.Application
import com.example.a2laureats.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class NobelApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@NobelApp)
            modules(appModule)
        }
    }
}
