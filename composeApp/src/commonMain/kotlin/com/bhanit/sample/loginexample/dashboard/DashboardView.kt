package com.bhanit.sample.loginexample.dashboard

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.bhanit.sample.loginexample.dashboard.tabs.AboutView
import com.bhanit.sample.loginexample.dashboard.tabs.HomeView
import com.bhanit.sample.loginexample.dashboard.tabs.SettingsView
import com.bhanit.sample.loginexample.util.Constants
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DashboardView(
    data: String,
    onNavigate: (String) -> Unit,
) {
    var selectedTab by remember { mutableStateOf(DashboardTab.HOME) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                DashboardTab.values().forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                DashboardTab.HOME -> HomeView(
                    items = Constants.componentList,
                    onItemClick = onNavigate
                )

                DashboardTab.ABOUT -> AboutView()
                DashboardTab.SETTINGS -> SettingsView()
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
    ABOUT("About", Icons.Default.Info),
    SETTINGS("Settings", Icons.Default.Settings)
}
