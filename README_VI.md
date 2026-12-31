# Play Together Lite Optimizer V1.5

## Điểm mới
- Giao diện gọn hơn, làm mới RAM/pin/trạng thái nhiệt.
- Nút mở game, mở cài đặt màn hình và trang thông tin game.
- Android package visibility dùng truy vấn launcher intent thay vì chỉ khai báo cứng package.
- Termux script báo cáo chỉ đọc.

## Build
- JDK 17
- Android SDK Platform 35
- Android Gradle Plugin 8.7.3
- Build task: `:app:assembleDebug`
- Output: `app/build/outputs/apk/debug/app-debug.apk`

Không kèm Gradle Wrapper. Dùng IDE Android trên máy để import dự án và build.

## Chạy Termux
```bash
cd ~/ptlite/PlayTogether_Lite_Optimizer_V1_5/termux
chmod +x ptlite-diagnose.sh
./ptlite-diagnose.sh
```

## Lưu ý kỹ thuật
- `com.vng.playtogether` là package ID cần xác minh trên chính thiết bị; nếu nút Mở game không tìm thấy, không được kết luận game chưa cài. Xác minh bằng cách mở trang thông tin ứng dụng từ Cài đặt Android, hoặc thay package ID sau khi xác nhận.
- Android 11+ package visibility hạn chế truy vấn ứng dụng. Manifest khai báo truy vấn launcher intent, nhưng vẫn có thể cần xác minh theo phiên bản game.
- Ứng dụng không có quyền điều khiển renderer, CPU/GPU hay lọc người chơi trong game.
- Không root, không hook/inject, không sửa APK game, không thao tác dữ liệu hoặc mạng game.
