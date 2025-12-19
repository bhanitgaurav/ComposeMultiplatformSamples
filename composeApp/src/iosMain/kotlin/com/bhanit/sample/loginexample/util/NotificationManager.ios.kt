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

package com.bhanit.sample.loginexample.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import platform.Foundation.timeIntervalSince1970
import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNTimeIntervalNotificationTrigger
import platform.UserNotifications.UNUserNotificationCenter

class IosNotificationManagerImpl : NotificationManager {
    override fun show(title: String, message: String) {
        val content = UNMutableNotificationContent()
        content.setTitle(title)
        content.setBody(message)
        content.setSound(platform.UserNotifications.UNNotificationSound.defaultSound)

        // Trigger after 1 second
        val trigger =
            UNTimeIntervalNotificationTrigger.triggerWithTimeInterval(1.0, repeats = false)
        val request = UNNotificationRequest.requestWithIdentifier(
            identifier = "notification_${platform.Foundation.NSDate().timeIntervalSince1970}",
            content = content,
            trigger = trigger
        )

        UNUserNotificationCenter.currentNotificationCenter()
            .addNotificationRequest(request) { error ->
                if (error != null) {
                    println("Error showing notification: ${error.localizedDescription}")
                }
            }
    }
}

@Composable
actual fun rememberNotificationManager(): NotificationManager {
    return remember { IosNotificationManagerImpl() }
}
