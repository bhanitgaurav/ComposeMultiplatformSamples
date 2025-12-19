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

package com.bhanit.sample.loginexample.features

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.bhanit.sample.loginexample.viewmodel.SwipeRefreshViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Preview
@Composable
fun SwipeRefreshPreview() {
    SwipeRefreshView(onBack = {})
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeRefreshView(
    onBack: () -> Unit,
) {
    val viewModel: SwipeRefreshViewModel = koinViewModel()
    val posts by viewModel.posts.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()
    val isInitialLoading by viewModel.isInitialLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    val state = rememberPullToRefreshState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Swipe to Refresh") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            if (isInitialLoading) {
                // Initial Load: Show Shimmer directly, NO PullToRefresh support yet
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(4) { PostItemShimmer() }
                }
            } else {
                // Content State: Enable PullToRefresh
                PullToRefreshBox(
                    isRefreshing = isRefreshing,
                    onRefresh = { viewModel.refreshData() },
                    state = state,
                    modifier = Modifier.fillMaxSize()
                ) {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        if (error != null) {
                            // Error State: Inside LazyColumn to keep scroll connection
                            item {
                                Box(
                                    modifier = Modifier.fillParentMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("Error: $error", color = MaterialTheme.colorScheme.error)
                                }
                            }
                        } else if (posts.isEmpty() && isRefreshing) {
                            // Shimmer (Refresh Clear) State
                            items(4) { PostItemShimmer() }
                        } else {
                            // Data State
                            items(posts) { post ->
                                ListItem(
                                    headlineContent = { Text(post.title, maxLines = 1) },
                                    supportingContent = { Text(post.body, maxLines = 2) },
                                    leadingContent = {
                                        Text(
                                            text = "#${post.id}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
