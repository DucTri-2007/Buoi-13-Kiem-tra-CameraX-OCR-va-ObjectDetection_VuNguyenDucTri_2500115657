package vn.edu.vlsc.lab_object_detection

import android.util.Log
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.objects.DetectedObject
import com.google.mlkit.vision.objects.ObjectDetection
import com.google.mlkit.vision.objects.defaults.ObjectDetectorOptions

/**
 * Analyzer nhận khung hình từ CameraX và chuyển cho ML Kit Object Detection.
 *
 * Quy tắc tài nguyên:
 * - imageProxy PHẢI được đóng đúng một lần; đóng trong addOnCompleteListener
 *   để đảm bảo đóng cả khi thành công lẫn thất bại.
 * - detector.close() được gọi từ Activity khi thoát.
 */
class ObjectAnalyzer(
    private val onResult: (objects: List<DetectedObject>, imageWidth: Int, imageHeight: Int) -> Unit
) : ImageAnalysis.Analyzer {

    private val options = ObjectDetectorOptions.Builder()
        .setDetectorMode(ObjectDetectorOptions.STREAM_MODE)
        .enableMultipleObjects()
        .enableClassification()
        .build()

    private val detector = ObjectDetection.getClient(options)

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage == null) {
            imageProxy.close()
            return
        }

        val rotation = imageProxy.imageInfo.rotationDegrees
        val isRotated = rotation == 90 || rotation == 270

        // Kích thước upright: hoán đổi khi xoay 90/270 độ.
        val uprightWidth = if (isRotated) imageProxy.height else imageProxy.width
        val uprightHeight = if (isRotated) imageProxy.width else imageProxy.height

        val inputImage = InputImage.fromMediaImage(mediaImage, rotation)

        detector.process(inputImage)
            .addOnSuccessListener { objects ->
                onResult(objects, uprightWidth, uprightHeight)
            }
            .addOnFailureListener { e ->
                Log.e(TAG, "Nhận diện thất bại", e)
            }
            .addOnCompleteListener {
                imageProxy.close()
            }
    }

    fun close() {
        detector.close()
    }

    companion object {
        private const val TAG = "ObjectAnalyzer"
    }
}
