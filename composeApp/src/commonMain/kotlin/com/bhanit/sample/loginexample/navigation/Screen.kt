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
