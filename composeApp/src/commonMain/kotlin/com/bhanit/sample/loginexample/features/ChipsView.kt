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

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun ChipsPreview() {
    ChipsView(onBack = {})
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ChipsView(onBack: () -> Unit) {
    var selectedFilter by remember { mutableStateOf(false) }
    var inputChipVisible by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Chips") },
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // Assist Chips
            Text("Assist Chips", style = MaterialTheme.typography.titleMedium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = { /* Do something */ },
                    label = { Text("Assist Chip") },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Settings,
                            contentDescription = null,
                            Modifier.size(AssistChipDefaults.IconSize)
                        )
                    }
                )
                AssistChip(
                    onClick = { /* Do something */ },
                    label = { Text("With Icon") },
                    leadingIcon = {
                        Icon(
                            Icons.Default.DateRange,
                            contentDescription = null,
                            Modifier.size(AssistChipDefaults.IconSize)
                        )
                    }
                )
            }

            HorizontalDivider()

            // Filter Chips
            Text("Filter Chips", style = MaterialTheme.typography.titleMedium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = selectedFilter,
                    onClick = { selectedFilter = !selectedFilter },
                    label = { Text("Filter me") },
                    leadingIcon = if (selectedFilter) {
                        {
                            Icon(
                                Icons.Default.Check,
                                contentDescription = null,
                                Modifier.size(FilterChipDefaults.IconSize)
                            )
                        }
                    } else null
                )
                FilterChip(
                    selected = !selectedFilter,
                    onClick = { selectedFilter = !selectedFilter },
                    label = { Text("Or me") },
                    leadingIcon = if (!selectedFilter) {
                        {
                            Icon(
                                Icons.Default.Check,
                                contentDescription = null,
                                Modifier.size(FilterChipDefaults.IconSize)
                            )
                        }
                    } else null
                )
            }

            HorizontalDivider()

            // Input Chips
            Text("Input Chips", style = MaterialTheme.typography.titleMedium)
            if (inputChipVisible) {
                InputChip(
                    selected = false,
                    onClick = { /* Select */ },
                    label = { Text("Input Chip") },
                    trailingIcon = {
                        IconButton(
                            onClick = { inputChipVisible = false },
                            modifier = Modifier.size(InputChipDefaults.IconSize)
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Close")
                        }
                    }
                )
            } else {
                Button(onClick = { inputChipVisible = true }) { Text("Reset Input Chip") }
            }

            HorizontalDivider()

            // Suggestion Chips
            Text("Suggestion Chips", style = MaterialTheme.typography.titleMedium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SuggestionChip(
                    onClick = { },
                    label = { Text("Suggestion 1") }
                )
                SuggestionChip(
                    onClick = { },
                    label = { Text("Suggestion 2") }
                )
            }
        }
    }
}
