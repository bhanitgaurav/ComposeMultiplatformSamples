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
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledIconToggleButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun ButtonsPreview() {
    ButtonsView(onBack = {})
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ButtonsView(onBack: () -> Unit) {
    var isIconToggled by remember { mutableStateOf(false) }
    var splitButtonExpanded by remember { mutableStateOf(false) }
    var selectedSegment by remember { mutableStateOf(0) }
    var isFabMenuExpanded by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun showToast(message: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message, duration = SnackbarDuration.Short)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Buttons") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (isFabMenuExpanded) {
                    SmallFloatingActionButton(onClick = { showToast("Small FAB: Edit Clicked") }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit")
                    }
                    SmallFloatingActionButton(onClick = { showToast("Small FAB: Share Clicked") }) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                }
                FloatingActionButton(onClick = {
                    isFabMenuExpanded = !isFabMenuExpanded
                    showToast(if (isFabMenuExpanded) "FAB Menu Expanded" else "FAB Menu Collapsed")
                }) {
                    Icon(
                        if (isFabMenuExpanded) Icons.Default.Close else Icons.Default.Add,
                        contentDescription = "Menu"
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionHeader("Common Buttons")
            Button(onClick = { showToast("Filled Button Clicked") }) { Text("Filled Button") }
            FilledTonalButton(onClick = { showToast("Filled Tonal Button Clicked") }) { Text("Filled Tonal") }
            ElevatedButton(onClick = { showToast("Elevated Button Clicked") }) { Text("Elevated") }
            OutlinedButton(onClick = { showToast("Outlined Button Clicked") }) { Text("Outlined") }
            TextButton(onClick = { showToast("Text Button Clicked") }) { Text("Text") }

            HorizontalDivider()

            SectionHeader("Icon Buttons")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(onClick = { showToast("Icon Button (Favorite) Clicked") }) {
                    Icon(Icons.Default.Favorite, contentDescription = "Favorite")
                }
                FilledIconButton(onClick = { showToast("Filled Icon Button (Settings) Clicked") }) {
                    Icon(Icons.Default.Settings, contentDescription = "Settings")
                }
                FilledTonalIconButton(onClick = { showToast("Filled Tonal Icon Button (Edit) Clicked") }) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit")
                }
                OutlinedIconButton(onClick = { showToast("Outlined Icon Button (Delete) Clicked") }) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete")
                }
            }

            SectionHeader("Toggle Buttons")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconToggleButton(
                    checked = isIconToggled,
                    onCheckedChange = {
                        isIconToggled = it
                        showToast("Icon Toggle: ${if (it) "On" else "Off"}")
                    }
                ) {
                    Icon(
                        if (isIconToggled) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Toggle"
                    )
                }
                FilledIconToggleButton(
                    checked = isIconToggled,
                    onCheckedChange = {
                        isIconToggled = it
                        showToast("Filled Icon Toggle: ${if (it) "Locked" else "Unlocked"}")
                    }
                ) {
                    Icon(
                        if (isIconToggled) Icons.Default.Lock else Icons.Default.Check,
                        contentDescription = "Lock Toggle"
                    )
                }
            }

            HorizontalDivider()

            SectionHeader("Split Button")
            // Custom Split Button Implementation
            Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                Button(
                    onClick = { showToast("Split Main Action: Save Clicked") },
                    shape = androidx.compose.foundation.shape.CircleShape.copy(
                        topEnd = androidx.compose.foundation.shape.CornerSize(
                            0.dp
                        ), bottomEnd = androidx.compose.foundation.shape.CornerSize(0.dp)
                    )
                ) {
                    Text("Save")
                }
                VerticalDivider(
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxHeight().width(1.dp)
                )
                Button(
                    onClick = { splitButtonExpanded = true },
                    shape = androidx.compose.foundation.shape.CircleShape.copy(
                        topStart = androidx.compose.foundation.shape.CornerSize(
                            0.dp
                        ), bottomStart = androidx.compose.foundation.shape.CornerSize(0.dp)
                    ),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "Dropdown")
                    DropdownMenu(
                        expanded = splitButtonExpanded,
                        onDismissRequest = { splitButtonExpanded = false }) {
                        DropdownMenuItem(
                            text = { Text("Save as...") },
                            onClick = {
                                splitButtonExpanded = false
                                showToast("Split Option: Save as... Clicked")
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Export") },
                            onClick = {
                                splitButtonExpanded = false
                                showToast("Split Option: Export Clicked")
                            }
                        )
                    }
                }
            }

            HorizontalDivider()

            SectionHeader("Button Groups")
            Text("Standard Button Group", style = MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { showToast("Group 1: Option One Clicked") }) { Text("One") }
                OutlinedButton(onClick = { showToast("Group 1: Option Two Clicked") }) { Text("Two") }
                OutlinedButton(onClick = { showToast("Group 1: Option Three Clicked") }) { Text("Three") }
            }

            Spacer(Modifier.height(8.dp))
            Text("Connected Button Group", style = MaterialTheme.typography.bodySmall)
            // Simulated Segmented/Connected Group
            Row {
                val cornersStart = MaterialTheme.shapes.extraLarge.copy(
                    topEnd = androidx.compose.foundation.shape.CornerSize(0.dp),
                    bottomEnd = androidx.compose.foundation.shape.CornerSize(0.dp)
                )
                val cornersMid = androidx.compose.ui.graphics.RectangleShape
                val cornersEnd = MaterialTheme.shapes.extraLarge.copy(
                    topStart = androidx.compose.foundation.shape.CornerSize(0.dp),
                    bottomStart = androidx.compose.foundation.shape.CornerSize(0.dp)
                )

                OutlinedButton(
                    onClick = {
                        selectedSegment = 0
                        showToast("Segment: Day Selected")
                    },
                    shape = cornersStart,
                    colors = if (selectedSegment == 0) ButtonDefaults.outlinedButtonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ) else ButtonDefaults.outlinedButtonColors(),
                    modifier = Modifier.weight(1f)
                ) { Text("Day") }
                OutlinedButton(
                    onClick = {
                        selectedSegment = 1
                        showToast("Segment: Week Selected")
                    },
                    shape = cornersMid,
                    colors = if (selectedSegment == 1) ButtonDefaults.outlinedButtonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ) else ButtonDefaults.outlinedButtonColors(),
                    modifier = Modifier.weight(1f)
                ) { Text("Week") }
                OutlinedButton(
                    onClick = {
                        selectedSegment = 2
                        showToast("Segment: Month Selected")
                    },
                    shape = cornersEnd,
                    colors = if (selectedSegment == 2) ButtonDefaults.outlinedButtonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ) else ButtonDefaults.outlinedButtonColors(),
                    modifier = Modifier.weight(1f)
                ) { Text("Month") }
            }

            HorizontalDivider()

            SectionHeader("FAB Variants")
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SmallFloatingActionButton(onClick = { showToast("Small FAB Clicked") }) {
                    Icon(Icons.Default.Add, "Small")
                }
                FloatingActionButton(onClick = { showToast("Regular FAB Clicked") }) {
                    Icon(Icons.Default.Add, "Regular")
                }
                LargeFloatingActionButton(onClick = { showToast("Large FAB Clicked") }) {
                    Icon(Icons.Default.Add, "Large")
                }
            }
            Spacer(Modifier.height(8.dp))
            ExtendedFloatingActionButton(
                onClick = { showToast("Extended FAB Clicked") },
                icon = { Icon(Icons.Default.Add, "Extended") },
                text = { Text("Extended FAB") }
            )

            Spacer(Modifier.height(64.dp)) // Extra space for FAB Menu at bottom
        }
    }
}
