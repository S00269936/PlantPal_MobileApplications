package com.example.plantpal.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.graphics.Bitmap
//permissions
import android.Manifest
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
//camera
import androidx.camera.view.LifecycleCameraController
//compose context
import androidx.compose.ui.platform.LocalContext
//camera preview
import androidx.camera.view.PreviewView
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.draw.clipToBounds
//lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
//photo capture
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
//display captured photo
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
//fixing photo rotation
import android.graphics.Matrix
//photo storage
//sources
//https://developer.android.com/training/data-storage/app-specific
//https://developer.android.com/reference/java/io/FileOutputStream
import android.content.Context
import java.io.File
import java.io.FileOutputStream

//taken from CameraX code on moodle
@Composable
fun CameraScreen(
    onBackClick: () -> Unit,
    onSavePhoto: (String) -> Unit,
    useWideLayout: Boolean = false
) {
    val context = LocalContext.current
    //checks for camera permission
    var allowed by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }
    //stores photos and messages
    var photo by remember {
        mutableStateOf<Bitmap?>(null)
    }
    var message by remember {
        mutableStateOf("")
    }
    //stores the location of the saved photo
    var photoPath by remember {
        mutableStateOf("")
    }
    //controller
    val camera = remember {
        LifecycleCameraController(context)
    }
    //get permission
    val permission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        allowed = granted
        if (!granted) {
            message = "Camera permission denied"
        } else {
            message = ""
        }
    }
    val lifecycleOwner = LocalLifecycleOwner.current
    //connects camera to the lifecycle
    LaunchedEffect(allowed) {
        if (allowed) {
            try {
                camera.bindToLifecycle(lifecycleOwner)
                //lifecycle owner instead of this@Main is because
                //camera is being made in a separate composable
            } catch (e: Exception) {
                message = "Camera unavailable"
            }
        }
    }
    //stops the camera when leaving the screen
    DisposableEffect(camera) {
        onDispose {
            camera.unbind()
        }
    }
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Plant Camera",
            style = MaterialTheme.typography.headlineMedium
        )
        Text("Take a photograph of your plant")
        //show button if needed
        if (!allowed) {
            Button(
                onClick = {
                    permission.launch(Manifest.permission.CAMERA)
                }
            ) {
                Text("Allow Camera")
            }
        } else {
            //displays the wider camera layout
            if (useWideLayout) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    //displays the camera on the left
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CameraPreview(camera = camera)
                        CaptureButton(
                            camera = camera,
                            context = context,
                            onPhotoCaptured = { photo = it },
                            onMessage = { message = it }
                        )
                    }
                    //displays the captured photo on the right
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        photo?.let { bitmap ->
                            CapturedPhoto(
                                bitmap = bitmap,
                                onSaveClick = {
                                    try {
                                        photoPath = savePhoto(context, bitmap)
                                        message = "Photo saved"
                                        onSavePhoto(photoPath)
                                    } catch (e: Exception) {
                                        message = "Failed to save photo"
                                    }
                                }
                            )
                        } ?: Text("No photo captured yet")
                    }
                }
            } else {
                //displays the original compact layout
                CameraPreview(camera = camera)
                CaptureButton(
                    camera = camera,
                    context = context,
                    onPhotoCaptured = { photo = it },
                    onMessage = { message = it }
                )
                //displays the captured photo if one exists
                photo?.let { bitmap ->
                    Spacer(modifier = Modifier.height(24.dp))
                    CapturedPhoto(
                        bitmap = bitmap,
                        onSaveClick = {
                            try {
                                photoPath = savePhoto(context, bitmap)
                                message = "Photo saved"
                                onSavePhoto(photoPath)
                            } catch (e: Exception) {
                                message = "Failed to save photo"
                            }
                        }
                    )
                }
            }
        }
        if (message.isNotEmpty()) {
            Text(message)
        }
        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}

//displays live camera preview
@Composable
private fun CameraPreview(camera: LifecycleCameraController) {
    Box(
        modifier = Modifier.fillMaxWidth()
            .height(300.dp)
            .clipToBounds()
    ) {
        AndroidView(
            factory = { context ->
                PreviewView(context).apply {
                    implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                    controller = camera
                }
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}

//takes a photo
@Composable
private fun CaptureButton(
    camera: LifecycleCameraController,
    context: Context,
    onPhotoCaptured: (Bitmap) -> Unit,
    onMessage: (String) -> Unit
) {
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            onMessage("")
            camera.takePicture(
                ContextCompat.getMainExecutor(context),
                object : ImageCapture.OnImageCapturedCallback() {
                    override fun onCaptureSuccess(image: ImageProxy) {
                        try {
                            //converts the captured image to a bitmap
                            val bitmap = image.toBitmap()
                            //corrects the rotation of the image
                            val rotation = image.imageInfo.rotationDegrees
                            val matrix = Matrix().apply {
                                postRotate(rotation.toFloat())
                            }
                            //stores the corrected photo
                            val correctedPhoto = Bitmap.createBitmap(
                                bitmap, 0, 0,
                                bitmap.width, bitmap.height, matrix,
                                true
                            )
                            onPhotoCaptured(correctedPhoto)
                            onMessage("Photo captured")
                        } finally {
                            //releases image resources
                            image.close()
                        }
                    }
                    //handles errors when taking a photo
                    override fun onError(exception: ImageCaptureException) {
                        onMessage("Photo capture failed")
                    }
                }
            )
        }
    ) {
        Text("Take Photo")
    }
}

//displays the captured photo and save button
@Composable
private fun CapturedPhoto(
    bitmap: Bitmap,
    onSaveClick: () -> Unit
) {
    Image(
        bitmap = bitmap.asImageBitmap(),
        contentDescription = "Captured Photo",
        contentScale = ContentScale.Fit,
        modifier = Modifier.fillMaxWidth()
            .height(250.dp)
    )
    //saves the captured photo to internal storage
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = onSaveClick
    ) {
        Text("Save Photo")
    }
}

//based on Android documentation for app specific storage
//and bitmap compression, saves the captured photo as a jpeg
//and returns the file path for use with the room database
//https://developer.android.com/training/data-storage/app-specific
//https://developer.android.com/reference/android/graphics/Bitmap
//gpt helped with this step
//saves the captured photo to storage
private fun savePhoto(context: Context, bitmap: Bitmap): String {
    //creates the file
    val file = File(context.filesDir, "plant_${System.currentTimeMillis()}.jpg")
    //writes to file, like stream reader also compresses
    FileOutputStream(file).use { output ->
        //saves as jpeg, quality 90/100, output is where data goes
        if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 90, output)) {
            throw java.io.IOException("Failed to save photo")
        }
    }
    return file.absolutePath
}