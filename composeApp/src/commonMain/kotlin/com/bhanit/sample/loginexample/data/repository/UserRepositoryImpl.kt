package com.bhanit.sample.loginexample.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.bhanit.sample.loginexample.data.util.EncryptionHelper
import com.bhanit.sample.loginexample.domain.model.User
import com.bhanit.sample.loginexample.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepositoryImpl(
    private val dataStore: DataStore<Preferences>
) : UserRepository {

    private object PreferencesKeys {
        val USERNAME = stringPreferencesKey("username")
        val PASSWORD = stringPreferencesKey("password")
        val IS_BIOMETRIC_ENABLED = booleanPreferencesKey("is_biometric_enabled")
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

    override suspend fun setBiometricEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_BIOMETRIC_ENABLED] = enabled
        }
    }

    override fun isBiometricEnabled(): Flow<Boolean> {
        return dataStore.data.map { preferences ->
            preferences[PreferencesKeys.IS_BIOMETRIC_ENABLED] ?: false
        }
    }
}
