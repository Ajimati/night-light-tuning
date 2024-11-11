package com.example.parking.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("night-light-tuning", "engine ready=$ok ($message)") }
    }
}
