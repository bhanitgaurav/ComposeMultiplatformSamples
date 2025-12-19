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

package com.bhanit.sample.loginexample.dashboard

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.bhanit.sample.loginexample.dashboard.tabs.AboutView
import com.bhanit.sample.loginexample.dashboard.tabs.HomeView
import com.bhanit.sample.loginexample.dashboard.tabs.SettingsView
import com.bhanit.sample.loginexample.util.BackHandler
import com.bhanit.sample.loginexample.util.Constants
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DashboardView(
    data: String,
    onNavigate: (String) -> Unit,
    onExit: () -> Unit = {},
    onLogout: () -> Unit = {},
) {
    val backStack = rememberSaveable(
        saver = listSaver(
            save = { it.map { tab -> tab.name } },
            restore = { saved ->
                mutableStateListOf<DashboardTab>().apply {
                    addAll(saved.map { name -> DashboardTab.valueOf(name) })
                }
            }
        )
    ) { mutableStateListOf(DashboardTab.HOME) }
    val selectedTab = backStack.last()

    var lastBackPressTime by remember { mutableStateOf(0L) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    BackHandler(enabled = true) {
        if (backStack.size > 1) {
            backStack.removeAt(backStack.lastIndex)
        } else {
            val currentTime = Clock.System.now().toEpochMilliseconds()
            if (currentTime - lastBackPressTime < 2000) {
                onExit()
            } else {
                lastBackPressTime = currentTime
                scope.launch {
                    snackbarHostState.showSnackbar("Press back again to exit")
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (selectedTab != DashboardTab.ABOUT) {
                NavigationBar {
                    DashboardTab.values().forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = {
                                if (tab == DashboardTab.HOME) {
                                    backStack.clear()
                                    backStack.add(DashboardTab.HOME)
                                } else if (selectedTab != tab) {
                                    backStack.add(tab)
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            AnimatedContent(
                targetState = selectedTab,
                transitionSpec = {
                    slideInVertically(
                        initialOffsetY = { fullHeight -> fullHeight },
                        animationSpec = tween(300)
                    ) togetherWith slideOutVertically(
                        targetOffsetY = { fullHeight -> -fullHeight },
                        animationSpec = tween(300)
                    )
                },
                label = "DashboardTabTransition"
            ) { targetTab ->
                when (targetTab) {
                    DashboardTab.HOME -> HomeView(
                        username = data,
                        items = Constants.componentList,
                        onItemClick = onNavigate
                    )

                    DashboardTab.ABOUT -> AboutView()
                    DashboardTab.SETTINGS -> SettingsView(
                        onNavigateToProfile = { onNavigate("Profile") },
                        onLogout = onLogout
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun DashboardViewPreview() {
    DashboardView(data = "New User", onNavigate = {})
}

enum class DashboardTab(val label: String, val icon: ImageVector) {
    HOME("Home", Icons.Default.Home),
    ABOUT("Bhanit Gaurav", Icons.Default.Person),
    SETTINGS("Settings", Icons.Default.Settings)
}
