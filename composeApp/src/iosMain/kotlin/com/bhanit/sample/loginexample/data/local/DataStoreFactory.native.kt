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

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import kotlinx.cinterop.ExperimentalForeignApi
import okio.Path.Companion.toPath
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.Foundation.NSUserDomainMask

@OptIn(ExperimentalForeignApi::class)
actual fun createDataStore(): DataStore<Preferences> {
    return PreferenceDataStoreFactory.createWithPath(
        produceFile = {
            val documentDirectory: NSURL? = NSFileManager.defaultManager.URLForDirectory(
                directory = NSDocumentDirectory,
                inDomain = NSUserDomainMask,
                appropriateForURL = null,
                create = false,
                error = null,
            )
            val path = requireNotNull(documentDirectory).path + "/app.preferences_pb"
            path.toPath()
        }
    )
}
