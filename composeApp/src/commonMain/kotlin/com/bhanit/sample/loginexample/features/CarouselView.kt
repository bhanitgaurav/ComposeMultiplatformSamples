package com.bhanit.sample.loginexample.features

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun CarouselView(onBack: () -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Multi-browse", "Uncontained", "Hero", "Full-screen")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Carousel") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                edgePadding = 16.dp
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                when (selectedTab) {
                    0 -> MultiBrowseCarousel()
                    1 -> UncontainedCarousel()
                    2 -> HeroCarousel()
                    3 -> FullScreenCarousel()
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MultiBrowseCarousel() {
    val pagerState = rememberPagerState(pageCount = { 10 })
    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 48.dp),
        pageSpacing = 16.dp
    ) { page ->
        CarouselItem(
            page = page,
            pagerState = pagerState,
            height = 200.dp,
            parallax = true,
            scale = true
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun UncontainedCarousel() {
    // Simulating uncontained (scrolling list of smaller items)
    val pagerState = rememberPagerState(pageCount = { 10 })
    HorizontalPager(
        state = pagerState,
        pageSize = PageSize.Fixed(120.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        pageSpacing = 8.dp
    ) { page ->
        CarouselItem(
            page = page,
            pagerState = pagerState,
            height = 160.dp,
            scale = false
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HeroCarousel() {
    val pagerState = rememberPagerState(pageCount = { 10 })
    HorizontalPager(
        state = pagerState,
        contentPadding = PaddingValues(horizontal = 16.dp),
        pageSpacing = 0.dp
    ) { page ->
        CarouselItem(
            page = page,
            pagerState = pagerState,
            height = 300.dp,
            parallax = true,
            scale = false
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FullScreenCarousel() {
    val pagerState = rememberPagerState(pageCount = { 10 })
    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { page ->
        Box(Modifier.fillMaxSize()) {
            CarouselItem(
                page = page,
                pagerState = pagerState,
                height = 0.dp, // unused when fill max size modifier applied internally or handled
                modifier = Modifier.fillMaxSize(),
                parallax = true
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CarouselItem(
    page: Int,
    pagerState: PagerState,
    height: Dp,
    modifier: Modifier = Modifier,
    parallax: Boolean = false,
    scale: Boolean = false,
) {
    Card(
        modifier = modifier
            .height(if (height > 0.dp) height else Dp.Unspecified)
            .graphicsLayer {
                if (scale) {
                    val pageOffset = (
                            (pagerState.currentPage - page) + pagerState
                                .currentPageOffsetFraction
                            ).absoluteValue
                    val scale = lerp(
                        start = 0.85f,
                        stop = 1f,
                        fraction = 1f - pageOffset.coerceIn(0f, 1f)
                    )
                    scaleX = scale
                    scaleY = scale
                    alpha = lerp(
                        start = 0.5f,
                        stop = 1f,
                        fraction = 1f - pageOffset.coerceIn(0f, 1f)
                    )
                }
            }
    ) {
        Box(Modifier.fillMaxSize()) {
            // Parallax Background
            // Simulated by shifting content opposite to scroll
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Gray.copy(alpha = 0.3f))
                    .run {
                        if (parallax) {
                            graphicsLayer {
                                val pageOffset =
                                    (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
                                translationX = pageOffset * size.width * 0.5f
                            }
                        } else this
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                )
            }

            // Label
            Text(
                text = "Item $page",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
            )
        }
    }
}

fun lerp(start: Float, stop: Float, fraction: Float): Float {
    return (1 - fraction) * start + fraction * stop
}
