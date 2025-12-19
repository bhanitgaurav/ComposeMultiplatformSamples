package com.bhanit.sample.loginexample.di

import com.bhanit.sample.loginexample.data.local.createDataStore
import com.bhanit.sample.loginexample.data.repository.UserRepositoryImpl
import com.bhanit.sample.loginexample.domain.repository.UserRepository
import com.bhanit.sample.loginexample.domain.usecase.ClearUserUseCase
import com.bhanit.sample.loginexample.domain.usecase.GetUserUseCase
import com.bhanit.sample.loginexample.domain.usecase.SaveUserUseCase
import com.bhanit.sample.loginexample.domain.usecase.ValidateInputUseCase
import com.bhanit.sample.loginexample.viewmodel.LoginViewModel
import com.bhanit.sample.loginexample.viewmodel.RegisterViewModel
import com.bhanit.sample.loginexample.viewmodel.SettingsViewModel
import com.bhanit.sample.loginexample.viewmodel.SplashViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { createDataStore() }
    single<UserRepository> { UserRepositoryImpl(get()) }
    
    // Use Cases
    single { SaveUserUseCase(get()) }
    single { GetUserUseCase(get()) }
    single { ClearUserUseCase(get()) }
    single { ValidateInputUseCase() }
    
    // ViewModels
    viewModel { SplashViewModel(get()) }
    viewModel { LoginViewModel(get(), get(), get()) }
    viewModel { RegisterViewModel(get(), get()) }
    viewModel { SettingsViewModel(get()) }
}
