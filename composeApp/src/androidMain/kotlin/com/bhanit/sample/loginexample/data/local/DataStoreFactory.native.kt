/*
 * Implemented by Bhanit Gaurav
 * Date: 20 Dec 2025
 *
 * This file is part of a learning and experimental project.
 * It was written to explore concepts, patterns, and APIs
 * through hands-on practice and personal experimentation.
 *
 * Website: https://bhanit.com
 * GitHub: https://github.com/bhanitgaurav
 * Medium: https://medium.com/@bhanitgaurav 
 */

package com.bhanit.sample.loginexample.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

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
