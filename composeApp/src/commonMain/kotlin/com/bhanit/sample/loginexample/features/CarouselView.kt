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

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import kotlinx.coroutines.delay
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.math.absoluteValue


val picsumImageUrls = listOf(
    "https://picsum.photos/id/10/600/400",
    "https://picsum.photos/id/20/600/400",
    "https://picsum.photos/id/30/600/400",
    "https://picsum.photos/id/40/600/400",
    "https://picsum.photos/id/50/600/400",
    "https://picsum.photos/id/60/600/400",
    "https://picsum.photos/id/70/600/400",
    "https://picsum.photos/id/80/600/400",
    "https://picsum.photos/id/90/600/400",
    "https://picsum.photos/id/100/600/400"
)

@Preview
@Composable
fun CarouselPreview() {
    CarouselView(onBack = {}, onImageClick = {})
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun CarouselView(onBack: () -> Unit, onImageClick: (String) -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Multi-browse", "Uncontained", "Hero", "Full-screen", "Centered")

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
                    0 -> MultiBrowseCarousel(onImageClick)
                    1 -> UncontainedCarousel(onImageClick)
                    2 -> HeroCarousel(onImageClick)
                    3 -> FullScreenCarousel(onImageClick)
                    4 -> CenteredCarousel(onImageClick)
                }
            }
        }
    }
}

@Composable
fun PageIndicator(pagerState: PagerState, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .wrapContentHeight()
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(pagerState.pageCount) { iteration ->
            val color =
                if (pagerState.currentPage == iteration) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer
            Box(
                modifier = Modifier
                    .padding(2.dp)
                    .clip(CircleShape)
                    .background(color)
                    .size(8.dp)
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MultiBrowseCarousel(onImageClick: (String) -> Unit) {
    val pagerState = rememberPagerState(pageCount = { picsumImageUrls.size })

    LaunchedEffect(pagerState) {
        while (true) {
            delay(500)
            if (!pagerState.isScrollInProgress) {
                val nextPage = (pagerState.currentPage + 1) % picsumImageUrls.size
                try {
                    if (nextPage == 0 && pagerState.currentPage == picsumImageUrls.size - 1) {
                        pagerState.animateScrollToPage(0)
                    } else {
                        pagerState.animateScrollToPage(nextPage)
                    }
                } catch (e: Exception) {
                    // Ignore cancellation from user interaction
                }
            }
        }
    }

    Column {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 48.dp),
            pageSpacing = 16.dp
        ) { page ->
            CarouselItem(
                page = page,
                imageUrl = picsumImageUrls[page],
                pagerState = pagerState,
                height = 200.dp,
                parallax = true,
                scale = true,
                onClick = { onImageClick(picsumImageUrls[page]) }
            )
        }
        PageIndicator(pagerState, Modifier.padding(top = 16.dp))
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun UncontainedCarousel(onImageClick: (String) -> Unit) {
    // Simulating uncontained (scrolling list of smaller items)
    val pagerState = rememberPagerState(pageCount = { picsumImageUrls.size })
    Column {
        HorizontalPager(
            state = pagerState,
            pageSize = PageSize.Fixed(120.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            pageSpacing = 8.dp
        ) { page ->
            CarouselItem(
                page = page,
                imageUrl = picsumImageUrls[page],
                pagerState = pagerState,
                height = 160.dp,
                scale = false,
                onClick = { onImageClick(picsumImageUrls[page]) }
            )
        }
        PageIndicator(pagerState, Modifier.padding(top = 16.dp))
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HeroCarousel(onImageClick: (String) -> Unit) {
    val pagerState = rememberPagerState(pageCount = { picsumImageUrls.size })
    Column {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            pageSpacing = 10.dp
        ) { page ->
            CarouselItem(
                page = page,
                imageUrl = picsumImageUrls[page],
                pagerState = pagerState,
                height = 300.dp,
                parallax = true,
                scale = false,
                onClick = { onImageClick(picsumImageUrls[page]) }
            )
        }
        PageIndicator(pagerState, Modifier.padding(top = 16.dp))
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun FullScreenCarousel(onImageClick: (String) -> Unit) {
    val pagerState = rememberPagerState(pageCount = { picsumImageUrls.size })

    // For fullscreen, indicators are usually overlaid
    Box(Modifier.fillMaxSize()) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            CarouselItem(
                page = page,
                imageUrl = picsumImageUrls[page],
                pagerState = pagerState,
                height = 0.dp, // unused when fill max size modifier applied internally or handled
                modifier = Modifier.fillMaxSize(),
                parallax = true,
                onClick = { onImageClick(picsumImageUrls[page]) }
            )
        }
        PageIndicator(pagerState, Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp))
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CenteredCarousel(onImageClick: (String) -> Unit) {
    val pagerState = rememberPagerState(pageCount = { picsumImageUrls.size })
    Column {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 64.dp), // More padding for centered look
            pageSpacing = 24.dp
        ) { page ->
            CarouselItem(
                page = page,
                imageUrl = picsumImageUrls[page],
                pagerState = pagerState,
                height = 250.dp,
                parallax = false,
                scale = true, // Scale effect for centered focus
                onClick = { onImageClick(picsumImageUrls[page]) }
            )
        }
        PageIndicator(pagerState, Modifier.padding(top = 16.dp))
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CarouselItem(
    page: Int,
    imageUrl: String,
    pagerState: PagerState,
    height: Dp,
    modifier: Modifier = Modifier,
    parallax: Boolean = false,
    scale: Boolean = false,
    onClick: () -> Unit = {},
) {
    Card(
        onClick = onClick,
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
                AsyncImage(
                    model = imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Label
            Text(
                text = "Item $page",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
            )
        }
    }
}

fun lerp(start: Float, stop: Float, fraction: Float): Float {
    return (1 - fraction) * start + fraction * stop
}
