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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bhanit.sample.loginexample.viewmodel.PaginationViewModel
import kotlinx.coroutines.flow.filter
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaginationView(
    onBack: () -> Unit,
) {
    val viewModel: PaginationViewModel = koinViewModel()
    val posts by viewModel.posts.collectAsState()
    val isLoading by viewModel.isLoadingPage.collectAsState()
    val error by viewModel.error.collectAsState()
    val endOfList by viewModel.endOfList.collectAsState()

    val isRefreshing by viewModel.isRefreshing.collectAsState()
    val isInitialLoading by viewModel.isInitialLoading.collectAsState()

    val listState = rememberLazyListState()
    val pullRefreshState = rememberPullToRefreshState()

    // Pagination Logic
    LaunchedEffect(listState) {
        snapshotFlow {
            val layoutInfo = listState.layoutInfo
            val totalItems = layoutInfo.totalItemsCount
            val lastVisibleItemIndex = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0

            // Trigger load when within 3 items of end
            totalItems > 0 && lastVisibleItemIndex >= (totalItems - 3)
        }
            .filter { it }
            .collect {
                viewModel.loadNextPage()
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pagination (Infinite Scroll)") },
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
                PullToRefreshBox(
                    isRefreshing = isRefreshing,
                    onRefresh = { viewModel.refreshData() },
                    state = pullRefreshState,
                    modifier = Modifier.fillMaxSize()
                ) {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        if (error != null && posts.isEmpty()) {
                            // Full Screen Error (when list is empty)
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
                            // Data List
                            itemsIndexed(posts) { index, post ->
                                ListItem(
                                    headlineContent = {
                                        Text(
                                            "${index + 1}. ${post.title}",
                                            maxLines = 1
                                        )
                                    },
                                    supportingContent = { Text(post.body, maxLines = 2) },
                                    leadingContent = {
                                        Text(
                                            text = "#${post.id}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }
                                )
                            }

                            // Bottom Loader / Error / Footer
                            item {
                                if (isLoading) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator()
                                    }
                                } else if (error != null) {
                                    // Pagination Error (at bottom)
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            "Error loading more: $error",
                                            color = MaterialTheme.colorScheme.error
                                        )
                                    }
                                } else if (endOfList) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            "End of list",
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
