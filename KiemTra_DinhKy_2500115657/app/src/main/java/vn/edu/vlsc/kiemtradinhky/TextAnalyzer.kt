package vn.edu.vlsc.kiemtradinhky

import android.util.Log
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.Text
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

/**
 * Analyzer nhận khung hình từ CameraX và chuyển cho ML Kit Text Recognition.
 *
 * Quy tắc tài nguyên:
 * - Khi tạm dừng (isPaused = true), đóng ngay imageProxy và không gửi vào recognizer.
 * - imageProxy.close() bắt buộc gọi trong addOnCompleteListener.
 * - recognizer.close() được gọi từ Activity khi onDestroy().
 */
class TextAnalyzer(
    private val onResult: (List<String>) -> Unit
) : ImageAnalysis.Analyzer {

    private val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    @Volatile
    var isPaused: Boolean = false

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        if (isPaused) {
            imageProxy.close()
            return
        }

        val mediaImage = imageProxy.image
        if (mediaImage == null) {
            imageProxy.close()
            return
        }

        val rotationDegrees = imageProxy.imageInfo.rotationDegrees
        val inputImage = InputImage.fromMediaImage(mediaImage, rotationDegrees)

        recognizer.process(inputImage)
            .addOnSuccessListener { visionText ->
                if (!isPaused) {
                    val lines = extractLines(visionText)
                    Log.d(TAG, "Nhận diện thành công: ${lines.size} dòng")
                    onResult(lines)
                }
            }
            .addOnFailureListener { e ->
                Log.e(TAG, "Nhận diện văn bản thất bại", e)
            }
            .addOnCompleteListener {
                imageProxy.close()
            }
    }

    private fun extractLines(visionText: Text): List<String> {
        val result = ArrayList<String>()
        for (block in visionText.textBlocks) {
            for (line in block.lines) {
                val trimmed = line.text.trim()
                if (trimmed.isNotEmpty()) {
                    result.add(trimmed)
                }
            }
        }
        return result
    }

    fun close() {
        recognizer.close()
    }

    companion object {
        private const val TAG = "TextAnalyzer"
    }
}
