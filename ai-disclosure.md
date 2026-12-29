# Khai báo sử dụng AI — Buổi 13 (Kiểm tra định kỳ & Object Detection)

| Mục | Nội dung |
|---|---|
| Sinh viên | Vũ Nguyễn Đức Trí — MSSV: `2500115657` |
| Công cụ AI đã dùng | Antigravity AI Assistant, sử dụng ngày 29/12/2026 |
| Nội dung được AI hỗ trợ | Khởi tạo cấu trúc project `KiemTra_DinhKy_2500115657` và `lab_object_detection` theo đúng yêu cầu trong `Buoi-13-Kiem-tra-CameraX-OCR-va-ObjectDetection.pdf`, cấu hình Gradle Kotlin DSL, cài đặt `MainActivity.kt`, `TextAnalyzer.kt`, `TextLineAdapter.kt`, `ObjectAnalyzer.kt`, `OverlayView.kt`, `README.md` và kiểm thử trên AVD `Pixel_7a`. |
| Sinh viên đã kiểm chứng | Đã biên dịch thành công cả hai ứng dụng (`./gradlew.bat assembleDebug` -> `BUILD SUCCESSFUL`), cài đặt và chạy kiểm thử trên AVD `Pixel_7a` không có lỗi crash trên Logcat. |
| Giới hạn đã biết | Mô hình ML Kit Text Recognition (`16.0.1`) và Object Detection (`17.0.2`) hoạt động on-device; khi chạy trên emulator không có camera vật lý hướng vào chữ in thật thì danh sách OCR sẽ chưa có dòng văn bản nào. |
