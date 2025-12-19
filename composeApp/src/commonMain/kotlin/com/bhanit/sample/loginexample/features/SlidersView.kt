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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SlidersView(onBack: () -> Unit) {
    var sliderPosition by remember { mutableFloatStateOf(0f) }
    var sliderStepsPosition by remember { mutableFloatStateOf(0f) }
    var rangeSliderPosition by remember { mutableStateOf(0f..100f) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sliders") },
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionHeader("Continuous Slider")
            Slider(
                value = sliderPosition,
                onValueChange = { sliderPosition = it }
            )
            Text(text = sliderPosition.toString())

            HorizontalDivider()

            SectionHeader("Discrete Slider (Steps)")
            Slider(
                value = sliderStepsPosition,
                onValueChange = { sliderStepsPosition = it },
                steps = 10,
                valueRange = 0f..100f
            )
            Text(text = sliderStepsPosition.toString())

            HorizontalDivider()

            SectionHeader("Range Slider")
            RangeSlider(
                value = rangeSliderPosition,
                onValueChange = { rangeSliderPosition = it },
                valueRange = 0f..100f
            )
            Text(text = "${rangeSliderPosition.start.toInt()} - ${rangeSliderPosition.endInclusive.toInt()}")
        }
    }
}
