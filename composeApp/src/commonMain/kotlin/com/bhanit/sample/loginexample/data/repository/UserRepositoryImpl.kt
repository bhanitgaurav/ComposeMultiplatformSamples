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

package com.bhanit.sample.loginexample.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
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
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val PRIMARY_COLOR = longPreferencesKey("primary_color")
        val SECONDARY_COLOR = longPreferencesKey("secondary_color")
        val TERTIARY_COLOR = longPreferencesKey("tertiary_color")
        val FONT_FAMILY = stringPreferencesKey("font_family")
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

    override suspend fun setThemeMode(mode: String) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.THEME_MODE] = mode
        }
    }

    override fun getThemeMode(): Flow<String> {
        return dataStore.data.map { preferences ->
            preferences[PreferencesKeys.THEME_MODE] ?: "LIGHT"
        }
    }

    override suspend fun setPrimaryColor(color: Long) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.PRIMARY_COLOR] = color
        }
    }

    override fun getPrimaryColor(): Flow<Long> {
        return dataStore.data.map { preferences ->
            preferences[PreferencesKeys.PRIMARY_COLOR] ?: 0xFF6200EE // Default Purple
        }
    }

    override suspend fun setSecondaryColor(color: Long) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.SECONDARY_COLOR] = color
        }
    }

    override fun getSecondaryColor(): Flow<Long> {
        return dataStore.data.map { preferences ->
            preferences[PreferencesKeys.SECONDARY_COLOR] ?: 0xFF03DAC6 // Default Teal
        }
    }

    override suspend fun setTertiaryColor(color: Long) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.TERTIARY_COLOR] = color
        }
    }

    override fun getTertiaryColor(): Flow<Long> {
        return dataStore.data.map { preferences ->
            preferences[PreferencesKeys.TERTIARY_COLOR] ?: 0xFF3700B3 // Default Dark Purple
        }
    }

    override suspend fun setFontFamily(font: String) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.FONT_FAMILY] = font
        }
    }

    override fun getFontFamily(): Flow<String> {
        return dataStore.data.map { preferences ->
            preferences[PreferencesKeys.FONT_FAMILY] ?: "Default"
        }
    }
}
