package com.bhanit.sample.loginexample.domain.repository

import com.bhanit.sample.loginexample.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun saveUser(user: User)
    fun getUser(): Flow<User?>
    suspend fun clearUser()
    suspend fun setBiometricEnabled(enabled: Boolean)
    fun isBiometricEnabled(): Flow<Boolean>
    suspend fun setThemeMode(mode: String)
    fun getThemeMode(): Flow<String>
    suspend fun setPrimaryColor(color: Long)
    fun getPrimaryColor(): Flow<Long>
    suspend fun setSecondaryColor(color: Long)
    fun getSecondaryColor(): Flow<Long>
    suspend fun setTertiaryColor(color: Long)
    fun getTertiaryColor(): Flow<Long>
    suspend fun setFontFamily(font: String)
    fun getFontFamily(): Flow<String>
}
