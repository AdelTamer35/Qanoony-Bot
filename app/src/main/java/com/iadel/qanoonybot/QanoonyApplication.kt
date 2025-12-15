package com.iadel.qanoonybot

import android.app.Application
import com.iadel.qanoonybot.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class QanoonyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@QanoonyApplication)
            modules(appModule)
        }
    }
}