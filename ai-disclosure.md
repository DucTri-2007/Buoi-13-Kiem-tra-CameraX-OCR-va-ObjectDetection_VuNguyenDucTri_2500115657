# Khai báo sử dụng AI — Buổi 13 (Kiểm tra định kỳ CameraX & ML Kit OCR)

| Mục | Nội dung |
|---|---|
| Sinh viên | Vũ Nguyễn Đức Trí — MSSV: `2500115657` |
| Công cụ AI đã dùng | Antigravity AI Assistant, sử dụng ngày 29/12/2026 |
| Nội dung được AI hỗ trợ | Khởi tạo cấu trúc project `KiemTra_DinhKy_2500115657` theo đúng yêu cầu đề kiểm tra định kỳ (`MainActivity.kt`, `TextAnalyzer.kt`, `TextLineAdapter.kt`, `activity_main.xml`, `item_text_line.xml`, `strings.xml`, `README.md`) và kiểm thử trên AVD `Pixel_7a`. |
| Sinh viên đã kiểm chứng | Đã biên dịch thành công (`./gradlew.bat assembleDebug` -> `BUILD SUCCESSFUL`), cài đặt và chạy kiểm thử trên AVD `Pixel_7a`, kiểm tra nút Tạm dừng/Tiếp tục và Logcat không có lỗi crash. |
| Giới hạn đã biết | Mô hình ML Kit Text Recognition (`16.0.1`) hoạt động on-device; khi chạy trên emulator không có camera vật lý hướng vào chữ in thật thì danh sách OCR sẽ chưa có dòng văn bản nào. |
