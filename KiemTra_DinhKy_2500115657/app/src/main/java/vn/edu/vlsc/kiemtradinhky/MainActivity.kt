package vn.edu.vlsc.kiemtradinhky

import android.Manifest
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import vn.edu.vlsc.kiemtradinhky.databinding.ActivityMainBinding
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var cameraProvider: ProcessCameraProvider? = null
    private val analysisExecutor: ExecutorService = Executors.newSingleThreadExecutor()
    private val textAdapter = TextLineAdapter()

    private val textAnalyzer = TextAnalyzer { lines ->
        runOnUiThread {
            if (!isPaused) {
                textAdapter.submitList(lines)
                if (lines.isEmpty()) {
                    binding.tvStatus.setText(R.string.status_scanning)
                } else {
                    binding.tvStatus.text = getString(R.string.status_detected_count, lines.size)
                }
            }
        }
    }

    private var isPaused = false

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            startCamera()
        } else {
            binding.tvStatus.setText(R.string.status_permission_denied)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        setupRecyclerView()
        setupButtons()

        val granted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

        if (granted) {
            startCamera()
        } else {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = textAdapter
        }
    }

    private fun setupButtons() {
        binding.btnPauseResume.setOnClickListener {
            isPaused = !isPaused
            textAnalyzer.isPaused = isPaused
            if (isPaused) {
                binding.btnPauseResume.setText(R.string.btn_resume)
                binding.tvStatus.setText(R.string.status_paused)
            } else {
                binding.btnPauseResume.setText(R.string.btn_pause)
                binding.tvStatus.setText(R.string.status_scanning)
            }
        }

        binding.btnCopy.setOnClickListener {
            val currentLines = textAdapter.currentList
            if (currentLines.isEmpty()) {
                Toast.makeText(this, R.string.msg_empty_copy, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val joinedText = currentLines.joinToString(separator = "\n")
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText(getString(R.string.clipboard_label), joinedText)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(this, R.string.msg_copied, Toast.LENGTH_SHORT).show()
        }
    }

    private fun startCamera() {
        binding.tvStatus.setText(R.string.status_starting)
        val future = ProcessCameraProvider.getInstance(this)
        future.addListener({
            try {
                cameraProvider = future.get()
                bindUseCases()
            } catch (e: Exception) {
                Log.e(TAG, "Không lấy được ProcessCameraProvider", e)
                binding.tvStatus.setText(R.string.status_camera_error)
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun bindUseCases() {
        val provider = cameraProvider ?: return

        val preview = Preview.Builder().build().also {
            it.surfaceProvider = binding.previewView.surfaceProvider
        }

        val analysis = ImageAnalysis.Builder()
            .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
            .build()
            .also {
                it.setAnalyzer(analysisExecutor, textAnalyzer)
            }

        try {
            provider.unbindAll()
            provider.bindToLifecycle(
                this,
                CameraSelector.DEFAULT_BACK_CAMERA,
                preview,
                analysis
            )
            binding.tvStatus.setText(R.string.status_scanning)
        } catch (e: IllegalArgumentException) {
            Log.e(TAG, "Thiết bị không có camera sau", e)
            binding.tvStatus.setText(R.string.status_camera_error)
        }
    }

    override fun onDestroy() {
        cameraProvider?.unbindAll()
        textAnalyzer.close()
        analysisExecutor.shutdown()
        super.onDestroy()
    }

    companion object {
        private const val TAG = "MainActivity"
    }
}
