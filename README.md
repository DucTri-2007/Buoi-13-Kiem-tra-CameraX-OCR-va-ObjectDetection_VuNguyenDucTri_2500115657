# Buổi 13 — Kiểm tra định kỳ (CameraX & ML Kit OCR)

- **Sinh viên:** Vũ Nguyễn Đức Trí
- **MSSV:** 2500115657

## Project
- [`KiemTra_DinhKy_2500115657`](KiemTra_DinhKy_2500115657/): Ứng dụng **VLSC Live Text Scanner** sử dụng CameraX (`Preview` + `ImageAnalysis`) và Google ML Kit Text Recognition (OCR) theo thời gian thực, hiển thị kết quả bằng `RecyclerView` (`ListAdapter` + `DiffUtil`), có nút **Tạm dừng / Tiếp tục** và **Sao chép** vào Clipboard.

## Hướng dẫn chạy
1. Mở thư mục `KiemTra_DinhKy_2500115657` bằng Android Studio.
2. Đảm bảo `local.properties` trỏ đúng tới `sdk.dir` trên máy của bạn.
3. Chạy ứng dụng trên thiết bị thật hoặc AVD có camera, cấp quyền camera khi được hỏi.

## Ảnh chụp minh chứng OCR

| Trạng thái khởi động / quét | Kết quả nhận diện OCR thực tế |
|---|---|
| ![OCR Scanning](KiemTra_DinhKy_2500115657/screenshots/ocr_scanning.png) | ![OCR Live Result](KiemTra_DinhKy_2500115657/screenshots/ocr_live_result.jpg) |
