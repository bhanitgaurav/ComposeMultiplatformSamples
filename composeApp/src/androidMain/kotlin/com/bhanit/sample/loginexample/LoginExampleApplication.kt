package com.bhanit.sample.loginexample

import android.app.Application
import android.util.Log

import com.bhanit.sample.loginexample.data.local.AndroidContextHolder
import com.bhanit.sample.loginexample.di.initKoin

class LoginExampleApplication : Application() {
    val TAG = "LoginExampleApplication";
    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "onCreate: ")
        AndroidContextHolder.context = this
        initKoin()
    }
}