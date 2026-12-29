# Lab Object Detection (`lab_object_detection`)

Ứng dụng thực hành Buổi 13: Nhận diện và khoanh vùng vật thể thời gian thực bằng **CameraX** (`Preview` + `ImageAnalysis`) và **Google ML Kit Object Detection & Tracking** (`STREAM_MODE`, `enableMultipleObjects()`, `enableClassification()`).

## Cấu trúc chính
- `MainActivity.kt`: Khởi tạo CameraX, xin quyền `CAMERA` qua `ActivityResultContracts.RequestPermission`, xử lý `WindowInsetsCompat`, giải phóng tài nguyên trong `onDestroy()`.
- `ObjectAnalyzer.kt`: Xử lý `ImageProxy`, hoán đổi kích thước upright khi `rotationDegrees` là 90/270, gọi `detector.process()` và đóng `imageProxy.close()` trong `addOnCompleteListener`.
- `OverlayView.kt`: Vẽ `boundingBox` và nhãn phân loại theo công thức `FILL_CENTER` khớp với `PreviewView`.

## Ảnh chụp minh chứng

![Object Detection](screenshots/object_detection.png)
