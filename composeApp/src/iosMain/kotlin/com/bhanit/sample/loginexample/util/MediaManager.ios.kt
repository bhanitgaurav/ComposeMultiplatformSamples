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
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.interop.LocalUIViewController
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.readBytes
import platform.PhotosUI.PHPickerConfiguration
import platform.PhotosUI.PHPickerFilter
import platform.PhotosUI.PHPickerResult
import platform.PhotosUI.PHPickerViewController
import platform.PhotosUI.PHPickerViewControllerDelegateProtocol
import platform.UIKit.UIImage
import platform.UIKit.UIImageJPEGRepresentation
import platform.UIKit.UIImagePickerController
import platform.UIKit.UIImagePickerControllerDelegateProtocol
import platform.UIKit.UIImagePickerControllerOriginalImage
import platform.UIKit.UIImagePickerControllerSourceType
import platform.UIKit.UINavigationControllerDelegateProtocol
import platform.UIKit.UIViewController
import platform.darwin.NSObject
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import platform.darwin.dispatch_group_create
import platform.darwin.dispatch_group_enter
import platform.darwin.dispatch_group_leave
import platform.darwin.dispatch_group_notify

@OptIn(ExperimentalForeignApi::class)
class IosMediaManager(
    private val viewController: UIViewController,
) : MediaManager {

    private val mediaPickerDelegate = MediaPickerDelegate()
    private val phPickerDelegate = PHPickerDelegate()

    override fun launchCamera(onResult: (ImageBitmap?) -> Unit) {
        showUIImagePicker(
            UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypeCamera,
            onResult
        )
    }

    override fun pickImage(onResult: (ImageBitmap?) -> Unit) {
        showUIImagePicker(
            UIImagePickerControllerSourceType.UIImagePickerControllerSourceTypePhotoLibrary,
            onResult
        )
    }

    override fun pickMultipleImages(onResult: (List<ImageBitmap>) -> Unit) {
        val configuration = PHPickerConfiguration().apply {
            selectionLimit = 0 // 0 means unlimited
            filter = PHPickerFilter.imagesFilter
        }

        val picker = PHPickerViewController(configuration = configuration)
        picker.delegate = phPickerDelegate
        phPickerDelegate.onResult = { images ->
            val bitmaps = images.mapNotNull { it.toImageBitmap() }
            onResult(bitmaps)
            picker.dismissViewControllerAnimated(true, completion = null)
        }

        viewController.presentViewController(picker, animated = true, completion = null)
    }

    private fun showUIImagePicker(
        sourceType: UIImagePickerControllerSourceType,
        onResult: (ImageBitmap?) -> Unit,
    ) {
        if (!UIImagePickerController.isSourceTypeAvailable(sourceType)) {
            return
        }

        val picker = UIImagePickerController()
        picker.sourceType = sourceType
        picker.allowsEditing = false
        picker.delegate = mediaPickerDelegate

        mediaPickerDelegate.onResult = { image ->
            onResult(image?.toImageBitmap())
            picker.dismissViewControllerAnimated(true, completion = null)
        }

        viewController.presentViewController(picker, animated = true, completion = null)
    }

    private fun UIImage.toImageBitmap(): ImageBitmap? {
        val data = UIImageJPEGRepresentation(this, 1.0) ?: return null
        val bytes = data.bytes?.readBytes(data.length.toInt()) ?: return null
        return org.jetbrains.skia.Image.makeFromEncoded(bytes).toComposeImageBitmap()
    }
}

class MediaPickerDelegate : NSObject(), UIImagePickerControllerDelegateProtocol,
    UINavigationControllerDelegateProtocol {
    var onResult: ((UIImage?) -> Unit)? = null

    override fun imagePickerController(
        picker: UIImagePickerController,
        didFinishPickingMediaWithInfo: Map<Any?, *>,
    ) {
        val image = didFinishPickingMediaWithInfo[UIImagePickerControllerOriginalImage] as? UIImage
        onResult?.invoke(image)
    }

    override fun imagePickerControllerDidCancel(picker: UIImagePickerController) {
        onResult?.invoke(null)
    }
}

class PHPickerDelegate : NSObject(), PHPickerViewControllerDelegateProtocol {
    var onResult: ((List<UIImage>) -> Unit)? = null

    override fun picker(picker: PHPickerViewController, didFinishPicking: List<*>) {
        println("PHPicker: didFinishPicking with ${didFinishPicking.size} items")
        picker.dismissViewControllerAnimated(true, completion = null)

        if (didFinishPicking.isEmpty()) {
            onResult?.invoke(emptyList())
            return
        }

        val images = mutableListOf<UIImage>()
        val dispatchGroup = dispatch_group_create()

        for (result in didFinishPicking) {
            val itemProvider = (result as? PHPickerResult)?.itemProvider ?: continue

            // "public.image" is the standard type identifier for images (UTTypeImage)
            if (itemProvider.hasItemConformingToTypeIdentifier("public.image")) {
                println("PHPicker: Item conforms to public.image")
                dispatch_group_enter(dispatchGroup)

                itemProvider.loadDataRepresentationForTypeIdentifier("public.image") { data, error ->
                    dispatch_async(dispatch_get_main_queue()) {
                        if (data != null) {
                            val image = UIImage(data = data)
                            println("PHPicker: Loaded UIImage from data successfully")
                            images.add(image)
                        } else {
                            println("PHPicker: Failed to load data: $error")
                        }
                        dispatch_group_leave(dispatchGroup)
                    }
                }
            } else {
                println("PHPicker: Item does NOT conform to public.image")
            }
        }

        dispatch_group_notify(dispatchGroup, dispatch_get_main_queue()) {
            println("PHPicker: All items processed. Returning ${images.size} images.")
            onResult?.invoke(images)
        }
    }
}

@Composable
actual fun rememberMediaManager(): MediaManager {
    val viewController = LocalUIViewController.current
    return remember(viewController) { IosMediaManager(viewController) }
}
