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

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DockedSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.ListItem
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun AppBarPreview() {
    AppBarView(onBack = {})
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBarView(onBack: () -> Unit) {
    var selectedType by remember { mutableStateOf(TopBarType.Small) }
    val scrollBehavior = when (selectedType) {
        TopBarType.Small -> TopAppBarDefaults.enterAlwaysScrollBehavior()
        TopBarType.Center -> TopAppBarDefaults.pinnedScrollBehavior()
        TopBarType.Medium -> TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
        TopBarType.Large -> TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    }

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            when (selectedType) {
                TopBarType.Small -> TopAppBar(
                    title = { Text("Small Top App Bar") },
                    navigationIcon = { BackIcon(onBack) },
                    scrollBehavior = scrollBehavior
                )

                TopBarType.Center -> CenterAlignedTopAppBar(
                    title = { Text("Center Aligned") },
                    navigationIcon = { BackIcon(onBack) },
                    scrollBehavior = scrollBehavior
                )

                TopBarType.Medium -> MediumTopAppBar(
                    title = { Text("Medium Top App Bar") },
                    navigationIcon = { BackIcon(onBack) },
                    scrollBehavior = scrollBehavior
                )

                TopBarType.Large -> LargeTopAppBar(
                    title = { Text("Large Top App Bar") },
                    navigationIcon = { BackIcon(onBack) },
                    scrollBehavior = scrollBehavior
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Control Panel
            SectionHeader("Select Top App Bar Type:")

            SingleChoiceSegmentedButtonRow {
                TopBarType.values().forEach { type ->
                    SegmentedButton(
                        selected = selectedType == type,
                        onClick = { selectedType = type },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = type.ordinal,
                            count = TopBarType.values().size
                        ),
                        label = { Text(type.name) }
                    )
                }
            }

            HorizontalDivider()

            SectionHeader("Search Bar Example")

            var text by remember { mutableStateOf("") }
            var active by remember { mutableStateOf(false) }

            DockedSearchBar(
                inputField = {
                    androidx.compose.material3.SearchBarDefaults.InputField(
                        query = text,
                        onQueryChange = { text = it },
                        onSearch = { active = false },
                        expanded = active,
                        onExpandedChange = { active = it },
                        placeholder = { Text("Search...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    )
                },
                expanded = active,
                onExpandedChange = { active = it },
                modifier = Modifier.padding(16.dp).fillMaxWidth()
            ) {
                repeat(4) { idx ->
                    ListItem(
                        headlineContent = { Text("Suggestion $idx") },
                        leadingContent = {
                            Icon(
                                Icons.Default.DateRange,
                                contentDescription = null
                            )
                        },
                        modifier = Modifier.clickable {
                            text = "Suggestion $idx"
                            active = false
                        }
                    )
                }
            }

            // Dummy content for scrolling
            repeat(20) {
                Text(
                    "Item $it",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun BackIcon(onBack: () -> Unit) {
    IconButton(onClick = onBack) {
        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
    }
}

enum class TopBarType { Small, Center, Medium, Large }
