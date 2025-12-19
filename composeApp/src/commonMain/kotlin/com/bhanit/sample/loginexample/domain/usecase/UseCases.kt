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

package com.bhanit.sample.loginexample.domain.usecase

import com.bhanit.sample.loginexample.domain.model.User
import com.bhanit.sample.loginexample.domain.repository.UserRepository

class SaveUserUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(user: User) = repository.saveUser(user)
}

class GetUserUseCase(private val repository: UserRepository) {
    operator fun invoke() = repository.getUser()
    fun isBiometricEnabled() = repository.isBiometricEnabled()
}

class ClearUserUseCase(private val repository: UserRepository) {
    suspend operator fun invoke() = repository.clearUser()
}

class ValidateInputUseCase {
    fun validateUsername(username: String): Boolean {
        return username.isNotBlank() && username.length >= 3
    }

    fun validatePassword(password: String): Boolean {
        return password.isNotBlank() && password.length >= 6
    }
}
