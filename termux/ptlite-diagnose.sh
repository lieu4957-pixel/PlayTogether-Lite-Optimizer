#!/data/data/com.termux/files/usr/bin/bash
set -u
OUT="$HOME/ptlite-report-$(date +%Y%m%d-%H%M%S).txt"
{
 echo "PLAY TOGETHER LITE OPTIMIZER V1.5 - DEVICE REPORT"
 date
 echo; echo "== DEVICE =="; getprop ro.product.model; getprop ro.build.version.release; getprop ro.build.version.sdk; getprop ro.build.version.incremental
 echo; echo "== MEMORY =="; free -h 2>/dev/null || head -n 12 /proc/meminfo
 echo; echo "== STORAGE =="; df -h "$HOME" 2>/dev/null
 echo; echo "== BATTERY =="; if command -v termux-battery-status >/dev/null 2>&1; then termux-battery-status; else echo "Termux:API chưa sẵn sàng"; fi
 echo; echo "== GAME CHECK =="; echo "Android 11+ có thể hạn chế package visibility. Dùng nút Mở game trong APK để kiểm tra khả năng khởi chạy."
 echo; echo "== CPU SNAPSHOT =="; top -b -n 1 2>/dev/null | head -n 15 || true
 echo; echo "Read-only report. Không dừng tiến trình, không xóa cache/dữ liệu, không sửa game."
} | tee "$OUT"
echo "Đã lưu: $OUT"
