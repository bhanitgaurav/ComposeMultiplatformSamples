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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DisplayMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun DateTimePickerPreview() {
    DateTimePickerView(onBack = {})
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateTimePickerView(onBack: () -> Unit) {
    var showModalPicker by remember { mutableStateOf(false) }
    var showInputPicker by remember { mutableStateOf(false) }
    var selectedDateMillis by remember { mutableStateOf<Long?>(null) }

    val dockedState = rememberDatePickerState()
    val modalState = rememberDatePickerState(initialSelectedDateMillis = selectedDateMillis)
    val inputState = rememberDatePickerState(
        initialDisplayMode = DisplayMode.Input,
        initialSelectedDateMillis = selectedDateMillis
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Date & Time") },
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
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Modal Pickers
            SectionHeader("Modal Pickers")

            if (selectedDateMillis != null) {
                Text(
                    text = "Selected Date: ${
                        com.bhanit.sample.loginexample.util.formatDate(
                            selectedDateMillis!!
                        )
                    }",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { showModalPicker = true }) {
                    Text(if (selectedDateMillis == null) "Pick Date" else "Modify Date")
                }
                OutlinedButton(onClick = { showInputPicker = true }) {
                    Text("Input Date")
                }
            }

            HorizontalDivider()

            // Docked Picker
            SectionHeader("Docked Picker")

            // Standard DatePicker embedded in the UI
            DatePicker(
                state = dockedState,
                modifier = Modifier.fillMaxWidth()
                    .height(500.dp) // Constrain height if needed or let it wrap
            )
        }
    }

    if (showModalPicker) {
        DatePickerDialog(
            onDismissRequest = { showModalPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedDateMillis = modalState.selectedDateMillis
                    showModalPicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showModalPicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = modalState)
        }
    }

    if (showInputPicker) {
        DatePickerDialog(
            onDismissRequest = { showInputPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedDateMillis = inputState.selectedDateMillis
                    showInputPicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showInputPicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = inputState)
        }
    }
}
