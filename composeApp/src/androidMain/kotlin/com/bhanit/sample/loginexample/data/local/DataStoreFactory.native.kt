package com.bhanit.sample.loginexample.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import java.io.File

object AndroidContextHolder {
    lateinit var context: Context
}

fun createDataStore(context: Context): DataStore<Preferences> {
    return androidx.datastore.preferences.core.PreferenceDataStoreFactory.create(
        produceFile = {
            context.filesDir.resolve("app.preferences_pb")
        }
    )
}

actual fun createDataStore(): DataStore<Preferences> {
    return createDataStore(AndroidContextHolder.context)
}
