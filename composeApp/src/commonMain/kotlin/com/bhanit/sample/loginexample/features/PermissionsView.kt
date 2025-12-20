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

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.dp
import com.bhanit.sample.loginexample.util.MediaManager
import com.bhanit.sample.loginexample.util.NotificationManager
import com.bhanit.sample.loginexample.util.rememberMediaManager
import com.bhanit.sample.loginexample.util.rememberNotificationManager
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
fun NotificationViewPreview() {
    PermissionsView(onBack = {})
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PermissionsView(onBack: () -> Unit) {
    val factory = rememberPermissionsControllerFactory()
    val controller = remember(factory) { factory.createPermissionsController() }
    BindEffect(controller)
    val notificationManager = rememberNotificationManager()
    val mediaManager = rememberMediaManager()
    rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Permissions & Hardware") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                SectionHeader("Camera")
                CameraSection(controller, mediaManager)
            }
            item {
                SectionHeader("Gallery / Image Picker")
                GallerySection(controller, mediaManager)
            }
            item {
                SectionHeader("Notifications")
                NotificationSection(controller, notificationManager)
            }
            item {
                Spacer(Modifier.height(50.dp))
            }
        }
    }
}

@Composable
fun CameraSection(
    controller: PermissionsController,
    mediaManager: MediaManager,
) {
    var capturedImage by remember { mutableStateOf<ImageBitmap?>(null) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = {
                scope.launch {
                    try {
                        if (controller.isPermissionGranted(Permission.CAMERA)) {
                            mediaManager.launchCamera { bitmap ->
                                capturedImage = bitmap
                            }
                        } else {
                            try {
                                controller.providePermission(Permission.CAMERA)
                                // Permission granted, launch camera
                                mediaManager.launchCamera { bitmap ->
                                    capturedImage = bitmap
                                }
                            } catch (e: Exception) {
                                println("Camera permission denied: ${e.message}")
                            }
                        }
                    } catch (e: Exception) {
                        println("Camera launch failed: ${e.message}")
                    }
                }
            }) {
                Text("Open Camera")
            }
        }

        Spacer(Modifier.height(8.dp))

        capturedImage?.let {
            Text("Captured Image:")
            Image(
                bitmap = it,
                contentDescription = "Captured",
                modifier = Modifier.size(150.dp).padding(4.dp)
            )
        }
    }
}

@Composable
fun GallerySection(
    controller: PermissionsController,
    mediaManager: MediaManager,
) {
    var isMultiple by remember { mutableStateOf(false) }
    val selectedImages = remember { mutableStateListOf<ImageBitmap>() }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Multiple Select")
            Switch(
                checked = isMultiple,
                onCheckedChange = { isMultiple = it }
            )
        }

        Spacer(Modifier.height(8.dp))

        Button(onClick = {
            scope.launch {
                try {
                    // Native Photo Picker does not require explicit manifest permissions
                    if (isMultiple) {
                        mediaManager.pickMultipleImages { bitmaps ->
                            selectedImages.clear()
                            selectedImages.addAll(bitmaps)
                        }
                    } else {
                        mediaManager.pickImage { bitmap ->
                            selectedImages.clear()
                            bitmap?.let { selectedImages.add(it) }
                        }
                    }
                } catch (e: Exception) {
                    println("Gallery launch failed: ${e.message}")
                }
            }
        }) {
            Text("Pick Image(s)")
        }

        Spacer(Modifier.height(16.dp))

        if (selectedImages.isNotEmpty()) {
            LazyRow {
                items(selectedImages) { bitmap ->
                    Image(
                        bitmap = bitmap,
                        contentDescription = "Selected",
                        modifier = Modifier.size(100.dp).padding(4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun NotificationSection(
    controller: PermissionsController,
    notificationManager: NotificationManager,
) {
    var title by remember { mutableStateOf("New Notification") }
    var message by remember { mutableStateOf("Here is your message!") }
    val scope = rememberCoroutineScope()
    var permissionStatus by remember { mutableStateOf("Unknown") }

    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text("Message") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        Text("Status: $permissionStatus", style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(8.dp))

        Button(onClick = {
            scope.launch {
                try {
                    if (controller.isPermissionGranted(Permission.REMOTE_NOTIFICATION)) {
                        notificationManager.show(title, message)
                        permissionStatus = "Granted"
                    } else {
                        controller.providePermission(Permission.REMOTE_NOTIFICATION)
                        notificationManager.show(title, message)
                        permissionStatus = "Granted"
                    }
                } catch (e: dev.icerock.moko.permissions.DeniedAlwaysException) {
                    permissionStatus = "Permanently Denied (Open Settings)"
                    println("Notification Permission permanently denied")
                } catch (e: dev.icerock.moko.permissions.DeniedException) {
                    permissionStatus = "Denied"
                    println("Notification Permission denied")
                } catch (e: Exception) {
                    permissionStatus = "Error: ${e.message}"
                    println("Notification Permission error: ${e.message}")
                }
            }
        }) {
            Text("Send Notification")
        }
    }
}
