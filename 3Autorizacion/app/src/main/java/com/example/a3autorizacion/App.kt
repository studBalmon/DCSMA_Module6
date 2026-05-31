package com.example.a3autorizacion

import android.app.Application
import com.example.a3autorizacion.di.AppContainer

class App : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
