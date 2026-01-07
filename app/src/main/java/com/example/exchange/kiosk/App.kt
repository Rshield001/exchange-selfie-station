package com.example.exchange.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("exchange-selfie-station", "engine ready=$ok ($message)") }
    }
}
