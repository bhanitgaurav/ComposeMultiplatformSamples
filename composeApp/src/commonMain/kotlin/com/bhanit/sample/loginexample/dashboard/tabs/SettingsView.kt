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
import androidx.compose.ui.text.style.TextAlign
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
    SettingsView(onLogout = {})
}

@Composable
fun SettingsView(
    viewModel: SettingsViewModel = koinViewModel(),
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
            snackbarHostState.showSnackbar("Password changed successfully")
            showPasswordDialog = false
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
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.Start,
        ) {
            Text(
                "Settings",
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Left
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Biometric Toggle
            if (isBiometricAvailable) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Enable Biometric Login",
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Switch(
                        checked = isBiometricEnabled,
                        onCheckedChange = { viewModel.toggleBiometric(it) }
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Theme Settings
            Text("Appearance", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            val themeMode by viewModel.themeMode.collectAsState()
            val primaryColor by viewModel.primaryColor.collectAsState()
            val secondaryColor by viewModel.secondaryColor.collectAsState()
            val tertiaryColor by viewModel.tertiaryColor.collectAsState()

            var showColorPicker by remember { mutableStateOf(false) }
            var activeColorPicker by remember { mutableStateOf("PRIMARY") }

            Column {
                listOf("LIGHT", "DARK", "CUSTOM").forEach { mode ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.setThemeMode(mode) }
                            .padding(vertical = 4.dp)
                    ) {
                        RadioButton(
                            selected = themeMode == mode,
                            onClick = { viewModel.setThemeMode(mode) }
                        )
                        Text(
                            text = when (mode) {
                                "LIGHT" -> "Light Theme"
                                "DARK" -> "Dark Theme"
                                else -> "Custom Theme"
                            },
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }

                if (themeMode == "CUSTOM") {
                    Spacer(modifier = Modifier.height(16.dp))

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
                }
            }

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



            Spacer(modifier = Modifier.height(24.dp))

            // Typography Settings
            Text("Typography", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            val fontFamilyName by viewModel.fontFamily.collectAsState()
            val fontOptions = listOf(
                "Default",
                "Serif",
                "SansSerif",
                "Monospace",
                "Cursive",
                "Poppins",
                "Merriweather",
                "Roboto"
            )

            Column {
                fontOptions.forEach { font ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.setFontFamily(font) }
                            .padding(vertical = 4.dp)
                    ) {
                        RadioButton(
                            selected = fontFamilyName == font,
                            onClick = { viewModel.setFontFamily(font) }
                        )
                        Text(
                            text = font,
                            style = MaterialTheme.typography.bodyLarge,
                            // Preview the font style in the list itself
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
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { showPasswordDialog = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Change Password")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.logout()
                    onLogout()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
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
