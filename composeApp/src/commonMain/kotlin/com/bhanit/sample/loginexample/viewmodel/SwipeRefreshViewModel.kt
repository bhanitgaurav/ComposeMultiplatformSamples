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

package com.bhanit.sample.loginexample.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bhanit.sample.loginexample.domain.model.Post
import com.bhanit.sample.loginexample.domain.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SwipeRefreshViewModel(
    private val repository: PostRepository,
) : ViewModel() {

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _isInitialLoading = MutableStateFlow(true)
    val isInitialLoading: StateFlow<Boolean> = _isInitialLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        initialLoad()
    }

    private fun initialLoad() {
        viewModelScope.launch {
            _isInitialLoading.value = true
            _error.value = null
            fetchRandomPosts()
            _isInitialLoading.value = false
        }
    }

    fun refreshData() {
        viewModelScope.launch {
            try {
                _isRefreshing.value = true
                _posts.value = emptyList() // Clear to trigger Shimmer
                _error.value = null

                // Add artificial delay to prevent "instant" failure which confuses P2R state
                kotlinx.coroutines.delay(1000)

                fetchRandomPosts()
            } finally {
                _isRefreshing.value = false
            }
        }
    }

    private suspend fun fetchRandomPosts() {
        // Fetch page 1 with 10 items and shuffle
        val result = repository.getPosts(page = 1, limit = 10)
        result.onSuccess {
            _posts.value = it.shuffled()
        }.onFailure {
            _error.value = mapError(it)
        }
    }

    private fun mapError(e: Throwable): String {
        return when {
            e.message?.contains(
                "Unable to resolve host",
                ignoreCase = true
            ) == true -> "No Internet Connection"

            e.message?.contains("timeout", ignoreCase = true) == true -> "Connection Timed Out"
            else -> "Something went wrong. Please try again."
        }
    }
}
