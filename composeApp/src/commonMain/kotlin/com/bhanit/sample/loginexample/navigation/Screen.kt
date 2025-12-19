package com.bhanit.sample.loginexample.navigation

import kotlinx.serialization.Serializable

sealed interface Screen {
    @Serializable
    data object Splash : Screen

    @Serializable
    data object Login : Screen

    @Serializable
    data object Register : Screen

    @Serializable
    data class Dashboard(val data: String) : Screen

    @Serializable
    data class ComponentDetail(val name: String) : Screen

    @Serializable
    data class FullImage(val imageUrl: String) : Screen

    @Serializable
    data object SwipeRefresh : Screen

    @Serializable
    data object Pagination : Screen

    @Serializable
    data object Profile : Screen
}
