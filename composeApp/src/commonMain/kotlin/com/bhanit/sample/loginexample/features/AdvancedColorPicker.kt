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

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvancedColorPicker(
    initialColor: Long,
    onDismiss: () -> Unit,
    onColorSelected: (Long) -> Unit,
) {
    var hexInput by remember { mutableStateOf(initialColor.toHex()) }
    var selectedColor by remember { mutableStateOf(initialColor) }
    var errorText by remember { mutableStateOf<String?>(null) }

    val colors = listOf(
        // Reds
        0xFFF44336, 0xFFE57373, 0xFFEF5350, 0xFFD32F2F, 0xFFC62828,
        // Pinks
        0xFFE91E63, 0xFFF06292, 0xFFEC407A, 0xFFC2185B, 0xFF880E4F,
        // Purples
        0xFF9C27B0, 0xFFBA68C8, 0xFFAB47BC, 0xFF7B1FA2, 0xFF4A148C,
        // Deep Purples
        0xFF673AB7, 0xFF9575CD, 0xFF7E57C2, 0xFF512DA8, 0xFF311B92,
        // Indigos
        0xFF3F51B5, 0xFF7986CB, 0xFF5C6BC0, 0xFF303F9F, 0xFF1A237E,
        // Blues
        0xFF2196F3, 0xFF64B5F6, 0xFF42A5F5, 0xFF1976D2, 0xFF0D47A1,
        // Light Blues
        0xFF03A9F4, 0xFF4FC3F7, 0xFF29B6F6, 0xFF0288D1, 0xFF01579B,
        // Cyans
        0xFF00BCD4, 0xFF4DD0E1, 0xFF26C6DA, 0xFF0097A7, 0xFF006064,
        // Teals
        0xFF009688, 0xFF4DB6AC, 0xFF26A69A, 0xFF00796B, 0xFF004D40,
        // Greens
        0xFF4CAF50, 0xFF81C784, 0xFF66BB6A, 0xFF388E3C, 0xFF1B5E20,
        // Light Greens
        0xFF8BC34A, 0xFFAED581, 0xFF9CCC65, 0xFF689F38, 0xFF33691E,
        // Limes
        0xFFCDDC39, 0xFFDCE775, 0xFFD4E157, 0xFFAFB42B, 0xFF827717,
        // Yellows
        0xFFFFEB3B, 0xFFFFF176, 0xFFFFEE58, 0xFFFBC02D, 0xFFF9A825,
        // Ambers
        0xFFFFC107, 0xFFFFD54F, 0xFFFFCA28, 0xFFFFA000, 0xFFFF6F00,
        // Oranges
        0xFFFF9800, 0xFFFFB74D, 0xFFFFA726, 0xFFF57C00, 0xFFE65100,
        // Deep of Oranges
        0xFFFF5722, 0xFFFF8A65, 0xFFFF7043, 0xFFE64A19, 0xFFBF360C,
        // Browns
        0xFF795548, 0xFFA1887F, 0xFF8D6E63, 0xFF5D4037, 0xFF3E2723,
        // Grey
        0xFF9E9E9E, 0xFFE0E0E0, 0xFFBDBDBD, 0xFF616161, 0xFF212121,
        // Blue Grey
        0xFF607D8B, 0xFF90A4AE, 0xFF78909C, 0xFF455A64, 0xFF263238
    )

    BasicAlertDialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Select a Color",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Preview Box
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Color(selectedColor))
                        .border(1.dp, MaterialTheme.colorScheme.onSurface, CircleShape)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Hex Input
                OutlinedTextField(
                    value = hexInput,
                    onValueChange = { input ->
                        hexInput = input
                        if (input.length == 8) { // AARRGGBB
                            try {
                                val newColor = input.toLong(16)
                                selectedColor = newColor
                                errorText = null
                            } catch (e: Exception) {
                                errorText = "Invalid Hex"
                            }
                        } else if (input.length == 6) { // RRGGBB
                            try {
                                val newColor = "FF$input".toLong(16)
                                selectedColor = newColor
                                errorText = null
                            } catch (e: Exception) {
                                // Ignore incomplete input
                            }
                        }
                    },
                    label = { Text("Hex Code (AARRGGBB or RRGGBB)") },
                    isError = errorText != null,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Ascii,
                        imeAction = ImeAction.Done
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                if (errorText != null) {
                    Text(
                        text = errorText ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Color Grid
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 40.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.height(200.dp)
                ) {
                    items(colors) { colorLong ->
                        val color = Color(colorLong)
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(color)
                                .border(
                                    width = if (selectedColor == colorLong) 3.dp else 0.dp,
                                    color = if (selectedColor == colorLong) MaterialTheme.colorScheme.onSurface else Color.Transparent,
                                    shape = CircleShape
                                )
                                .clickable {
                                    selectedColor = colorLong
                                    hexInput = colorLong.toHex()
                                    errorText = null
                                }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        onColorSelected(selectedColor)
                        onDismiss()
                    }) {
                        Text("Select")
                    }
                }
            }
        }
    }
}

fun Long.toHex(): String {
    return this.toString(16).uppercase().padStart(8, '0')
}
