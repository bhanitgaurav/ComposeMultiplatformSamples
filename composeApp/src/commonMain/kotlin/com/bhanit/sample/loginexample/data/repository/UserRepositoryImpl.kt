package com.bhanit.sample.loginexample.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.bhanit.sample.loginexample.data.local.createDataStore
import com.bhanit.sample.loginexample.domain.model.User
import com.bhanit.sample.loginexample.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

import com.bhanit.sample.loginexample.data.util.EncryptionHelper

class UserRepositoryImpl(
    private val dataStore: DataStore<Preferences>
) : UserRepository {

    private object PreferencesKeys {
        val USERNAME = stringPreferencesKey("username")
        val PASSWORD = stringPreferencesKey("password")
    }

    override suspend fun saveUser(user: User) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.USERNAME] = user.username
            preferences[PreferencesKeys.PASSWORD] = EncryptionHelper.encrypt(user.password)
        }
    }

    override fun getUser(): Flow<User?> {
        return dataStore.data.map { preferences ->
            val username = preferences[PreferencesKeys.USERNAME]
            val encryptedPassword = preferences[PreferencesKeys.PASSWORD]
            if (username != null && encryptedPassword != null) {
                User(username, EncryptionHelper.decrypt(encryptedPassword))
            } else {
                null
            }
        }
    }

    override suspend fun clearUser() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}
