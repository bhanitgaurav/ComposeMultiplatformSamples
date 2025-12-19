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

class PaginationViewModel(
    private val repository: PostRepository,
) : ViewModel() {

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _isInitialLoading = MutableStateFlow(true)
    val isInitialLoading: StateFlow<Boolean> = _isInitialLoading.asStateFlow()

    private val _isLoadingPage = MutableStateFlow(false)
    val isLoadingPage: StateFlow<Boolean> = _isLoadingPage.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _endOfList = MutableStateFlow(false)
    val endOfList: StateFlow<Boolean> = _endOfList.asStateFlow()

    private var currentPage = 1
    private val pageSize = 20

    init {
        loadNextPage(isInitial = true)
    }

    fun refreshData() {
        viewModelScope.launch {
            try {
                _isRefreshing.value = true
                _endOfList.value = false
                _error.value = null

                // Clear list to trigger Shimmer (UX decision)
                _posts.value = emptyList()
                currentPage = 1

                // Artificial delay for smooth P2R animation
                kotlinx.coroutines.delay(1000)

                loadPageInternal()
            } finally {
                _isRefreshing.value = false
            }
        }
    }

    fun loadNextPage(isInitial: Boolean = false) {
        if (_isLoadingPage.value || _endOfList.value || _isRefreshing.value) return

        viewModelScope.launch {
            if (isInitial) _isInitialLoading.value = true
            _isLoadingPage.value = true
            _error.value = null

            loadPageInternal()

            _isLoadingPage.value = false
            if (isInitial) _isInitialLoading.value = false
        }
    }

    private suspend fun loadPageInternal() {
        val result = repository.getPosts(page = currentPage, limit = pageSize)

        result.onSuccess { newPosts ->
            if (newPosts.isEmpty()) {
                _endOfList.value = true
            } else {
                if (currentPage == 1) {
                    _posts.value = newPosts
                } else {
                    _posts.value += newPosts
                }
                currentPage++
            }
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
