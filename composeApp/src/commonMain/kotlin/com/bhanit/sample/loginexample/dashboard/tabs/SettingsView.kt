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

package com.bhanit.sample.loginexample.dashboard.tabs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.bhanit.sample.loginexample.features.AdvancedColorPicker
import com.bhanit.sample.loginexample.util.rememberBiometricManager
import com.bhanit.sample.loginexample.viewmodel.ChangePasswordState
import com.bhanit.sample.loginexample.viewmodel.SettingsViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Preview
@Composable
fun SettingsPreview() {
    SettingsView(onNavigateToProfile = {}, onLogout = {})
}

@Composable
fun SettingsView(
    viewModel: SettingsViewModel = koinViewModel(),
    onNavigateToProfile: () -> Unit,
    onLogout: () -> Unit,
) {
    val isBiometricEnabled by viewModel.isBiometricEnabled.collectAsState()
    val changePasswordState by viewModel.changePasswordState.collectAsState()

    val biometricManager = rememberBiometricManager()
    val isBiometricAvailable = remember(biometricManager) { biometricManager.canAuthenticate() }

    var showPasswordDialog by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(changePasswordState) {
        if (changePasswordState is ChangePasswordState.Success) {
            showPasswordDialog = false
            snackbarHostState.showSnackbar("Password changed successfully")
            viewModel.resetChangePasswordState()
        } else if (changePasswordState is ChangePasswordState.Error) {
            snackbarHostState.showSnackbar((changePasswordState as ChangePasswordState.Error).message)
            viewModel.resetChangePasswordState()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.Start,
        ) {
            Text(
                "Settings",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Profile Section
            androidx.compose.material3.ElevatedCard(
                onClick = onNavigateToProfile,
                modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    androidx.compose.material3.Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        modifier = Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("My Profile", style = MaterialTheme.typography.titleMedium)
                        Text("View details", style = MaterialTheme.typography.bodyMedium)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    androidx.compose.material3.Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = "Go to Profile"
                    )
                }
            }

            // Security Section
            Text(
                "Security",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            androidx.compose.material3.Card(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 24.dp)
            ) {
                Column {
                    if (isBiometricAvailable) {
                        Row(
                            modifier = Modifier.fillMaxWidth()
                                .clickable { viewModel.toggleBiometric(!isBiometricEnabled) }
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            androidx.compose.material3.Icon(
                                Icons.Default.Fingerprint,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text("Biometric Login", modifier = Modifier.weight(1f))
                            Switch(
                                checked = isBiometricEnabled,
                                onCheckedChange = { viewModel.toggleBiometric(it) }
                            )
                        }
                        androidx.compose.material3.HorizontalDivider()
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().clickable { showPasswordDialog = true }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        androidx.compose.material3.Icon(
                            Icons.Default.Lock,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text("Change Password", modifier = Modifier.weight(1f))
                        androidx.compose.material3.Icon(
                            Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null
                        )
                    }
                }
            }

            // Appearance Section
            Text(
                "Appearance",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            androidx.compose.material3.Card(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 24.dp)
            ) {
                Column {
                    // Theme Mode
                    val themeMode by viewModel.themeMode.collectAsState()
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Theme", style = MaterialTheme.typography.labelLarge)
                        Spacer(modifier = Modifier.height(8.dp))
                        // Simple row of chips or radio buttons for theme
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            listOf("LIGHT", "DARK", "CUSTOM").forEach { mode ->
                                androidx.compose.material3.FilterChip(
                                    selected = themeMode == mode,
                                    onClick = { viewModel.setThemeMode(mode) },
                                    label = {
                                        Text(
                                            mode.lowercase().replaceFirstChar { it.uppercase() })
                                    },
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                            }
                        }
                    }

                    if (themeMode == "CUSTOM") {
                        androidx.compose.material3.HorizontalDivider()
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Custom Colors", style = MaterialTheme.typography.labelLarge)
                            Spacer(modifier = Modifier.height(16.dp))

                            val primaryColor by viewModel.primaryColor.collectAsState()
                            val secondaryColor by viewModel.secondaryColor.collectAsState()
                            val tertiaryColor by viewModel.tertiaryColor.collectAsState()

                            var showColorPicker by remember { mutableStateOf(false) }
                            var activeColorPicker by remember { mutableStateOf("PRIMARY") }

                            ColorSelectionRow(
                                label = "Primary Color",
                                description = "Used for key components like FABs, buttons, and active states.",
                                color = Color(primaryColor),
                                onClick = {
                                    showColorPicker = true
                                    activeColorPicker = "PRIMARY"
                                }
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            ColorSelectionRow(
                                label = "Secondary Color",
                                description = "Used for less prominent components like filter chips and floating content.",
                                color = Color(secondaryColor),
                                onClick = {
                                    showColorPicker = true
                                    activeColorPicker = "SECONDARY"
                                }
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            ColorSelectionRow(
                                label = "Tertiary Color",
                                description = "Used for contrasting accents that balance primary and secondary colors.",
                                color = Color(tertiaryColor),
                                onClick = {
                                    showColorPicker = true
                                    activeColorPicker = "TERTIARY"
                                }
                            )

                            if (showColorPicker) {
                                val initialColorLong = when (activeColorPicker) {
                                    "PRIMARY" -> primaryColor
                                    "SECONDARY" -> secondaryColor
                                    "TERTIARY" -> tertiaryColor
                                    else -> 0xFF000000
                                }

                                AdvancedColorPicker(
                                    initialColor = initialColorLong,
                                    onDismiss = { showColorPicker = false },
                                    onColorSelected = { colorLong ->
                                        when (activeColorPicker) {
                                            "PRIMARY" -> viewModel.setPrimaryColor(colorLong)
                                            "SECONDARY" -> viewModel.setSecondaryColor(colorLong)
                                            "TERTIARY" -> viewModel.setTertiaryColor(colorLong)
                                        }
                                        showColorPicker = false
                                    }
                                )
                            }
                        }
                    }

                    androidx.compose.material3.HorizontalDivider()

                    // Fonts
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Typography", style = MaterialTheme.typography.labelLarge)
                        Spacer(modifier = Modifier.height(8.dp))
                        val fontFamilyName by viewModel.fontFamily.collectAsState()
                        var showFontDialog by remember { mutableStateOf(false) }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showFontDialog = true },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = fontFamilyName,
                                    style = MaterialTheme.typography.bodyLarge
                                )
                                Text(
                                    text = "Tap to change font family",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            androidx.compose.material3.Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null
                            )
                        }

                        if (showFontDialog) {
                            TypographySelectionDialog(
                                currentFont = fontFamilyName,
                                onDismiss = { showFontDialog = false },
                                onFontSelected = { font ->
                                    viewModel.setFontFamily(font)
                                    showFontDialog = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = {
                    viewModel.logout()
                    onLogout()
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                )
            ) {
                androidx.compose.material3.Icon(
                    Icons.AutoMirrored.Filled.ExitToApp,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Logout")
            }
        }
    }

    if (showPasswordDialog) {
        ChangePasswordDialog(
            onDismiss = { showPasswordDialog = false },
            onConfirm = { old, new -> viewModel.changePassword(old, new) }
        )
    }
}

@Composable
fun TypographySelectionDialog(
    currentFont: String,
    onDismiss: () -> Unit,
    onFontSelected: (String) -> Unit,
) {
    val fonts = listOf(
        "Default",
        "Serif",
        "SansSerif",
        "Monospace",
        "Cursive",
        "Poppins",
        "Merriweather",
        "Roboto"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Select Font Family") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                fonts.forEach { font ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onFontSelected(font) }
                            .padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = font == currentFont,
                            onClick = { onFontSelected(font) }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = font,
                            style = MaterialTheme.typography.bodyLarge,
                            // Preview the font
                            fontFamily = when (font) {
                                "Serif" -> androidx.compose.ui.text.font.FontFamily.Serif
                                "SansSerif" -> androidx.compose.ui.text.font.FontFamily.SansSerif
                                "Monospace" -> androidx.compose.ui.text.font.FontFamily.Monospace
                                "Cursive" -> androidx.compose.ui.text.font.FontFamily.Cursive
                                "Poppins" -> androidx.compose.ui.text.font.FontFamily.Default
                                "Merriweather" -> androidx.compose.ui.text.font.FontFamily.Serif
                                "Roboto" -> androidx.compose.ui.text.font.FontFamily.SansSerif
                                else -> androidx.compose.ui.text.font.FontFamily.Default
                            },
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Close") // Redundant but follows dialog pattern
            }
        }
    )
}

@Composable
fun ColorCircle(color: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(color)
            .border(2.dp, MaterialTheme.colorScheme.onSurface, CircleShape)
            .clickable(onClick = onClick)
    )
}

@Composable
fun ChangePasswordDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit,
) {
    var oldPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Change Password") },
        text = {
            Column {
                OutlinedTextField(
                    value = oldPassword,
                    onValueChange = { oldPassword = it },
                    label = { Text("Old Password") },
                    visualTransformation = PasswordVisualTransformation()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = newPassword,
                    onValueChange = { newPassword = it },
                    label = { Text("New Password") },
                    visualTransformation = PasswordVisualTransformation()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirm(oldPassword, newPassword) }
            ) {
                Text("Change")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun ColorSelectionRow(
    label: String,
    description: String,
    color: Color,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(color)
                .border(1.dp, MaterialTheme.colorScheme.onSurface, CircleShape)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = label, style = MaterialTheme.typography.titleSmall)
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
