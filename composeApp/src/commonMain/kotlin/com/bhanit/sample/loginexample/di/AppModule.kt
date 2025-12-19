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
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { createDataStore() }
    // Network
    single {
        io.ktor.client.HttpClient {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        prettyPrint = true
                        isLenient = true
                    }
                )
            }
        }
    }

    // Repositories
    single<UserRepository> { UserRepositoryImpl(get()) }
    single<com.bhanit.sample.loginexample.domain.repository.PostRepository> {
        com.bhanit.sample.loginexample.data.repository.PostRepositoryImpl(get())
    }
    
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
    viewModel { com.bhanit.sample.loginexample.viewmodel.SwipeRefreshViewModel(get()) }
    viewModel { com.bhanit.sample.loginexample.viewmodel.PaginationViewModel(get()) }
    viewModel { com.bhanit.sample.loginexample.viewmodel.ProfileViewModel(get()) }
}
