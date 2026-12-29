# VLSC Live Text Scanner (`KiemTra_DinhKy_2500115657`)

- **Sinh viên:** Vũ Nguyễn Đức Trí
- **MSSV:** 2500115657
- **Package:** `vn.edu.vlsc.kiemtradinhky`

Ứng dụng Android nhận diện văn bản thời gian thực từ camera bằng **CameraX** (`Preview` + `ImageAnalysis`) và **Google ML Kit Text Recognition**.

## Tính năng chính
- Hiển thị luồng camera sau (`CameraSelector.DEFAULT_BACK_CAMERA`) liên tục và nhận diện văn bản theo thời gian thực.
- Hiển thị danh sách các dòng văn bản nhận diện được bằng `RecyclerView` + `ListAdapter` + `DiffUtil`.
- Nút **Tạm dừng / Tiếp tục**: khi tạm dừng, `TextAnalyzer` đóng ngay `ImageProxy` và không gửi khung hình mới vào bộ nhận diện (đóng băng danh sách hiện tại).
- Nút **Sao chép**: sao chép toàn bộ nội dung danh sách vào Clipboard hệ thống.
- Xin quyền `CAMERA` tại thời điểm chạy bằng `ActivityResultContracts.RequestPermission`, hiển thị thông báo tiếng Việt khi từ chối quyền và không gây crash.
- Quản lý tài nguyên chặt chẽ: gọi `imageProxy.close()` trong `addOnCompleteListener`; giải phóng `unbindAll()`, `recognizer.close()`, và `analysisExecutor.shutdown()` trong `onDestroy()`.

## Trade-off: `STRATEGY_KEEP_ONLY_LATEST` vs `STRATEGY_KEEP_ALL`
- **`STRATEGY_KEEP_ONLY_LATEST`**: Chỉ giữ khung hình mới nhất trong hàng đợi phân tích, tự động bỏ qua khung hình cũ nếu bộ nhận diện chưa xử lý xong. Phù hợp với OCR/Object Detection thời gian thực vì giữ độ trễ thấp và tiêu thụ bộ nhớ ổn định.
- **`STRATEGY_KEEP_ALL`**: Giữ lại mọi khung hình chưa được xử lý, làm tăng độ trễ (xử lý khung hình cũ) và có nguy cơ tràn bộ nhớ nếu tốc độ camera nhanh hơn tốc độ suy luận của ML Kit.

## Hướng dẫn chạy
1. Mở thư mục `KiemTra_DinhKy_2500115657` bằng Android Studio.
2. Đảm bảo `local.properties` trỏ đúng tới `sdk.dir` trên máy của bạn.
3. Chạy ứng dụng trên thiết bị thật hoặc AVD có camera, cấp quyền camera khi được hỏi.

## Ảnh chụp minh chứng

| Trạng thái khởi động / quét | Kết quả nhận diện OCR thực tế |
|---|---|
| ![OCR Scanning](screenshots/ocr_scanning.png) | ![OCR Live Result](screenshots/ocr_live_result.jpg) |
