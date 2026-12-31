package vn.liteoptimizer.playtogether;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private TextView report;
    private static final int BG = 0xFFF2F4F8;
    private static final int INK = 0xFF172033;
    private static final int MUTED = 0xFF647084;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        render();
        refresh();
    }

    private int dp(float n) {
        return (int)(n * getResources().getDisplayMetrics().density + .5f);
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        return t;
    }

    private void render() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(18), dp(24), dp(18), dp(24));
        page.setBackgroundColor(BG);

        TextView title = text("PLAY TOGETHER\nLITE OPTIMIZER", 25, INK);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 0, 0, dp(5));
        page.addView(title);

        TextView sub = text("V1.5  •  REDMI NOTE 12  •  ANDROID 15", 12, MUTED);
        sub.setGravity(Gravity.CENTER);
        sub.setPadding(0, 0, 0, dp(18));
        page.addView(sub);

        report = text("Đang đọc thông tin thiết bị…", 15, INK);
        report.setPadding(dp(16), dp(16), dp(16), dp(16));
        report.setBackgroundColor(0xFFFFFFFF);
        page.addView(report, new LinearLayout.LayoutParams(-1, -2));

        button(page, "LÀM MỚI THÔNG SỐ", v -> refresh());
        button(page, "MỞ PLAY TOGETHER", v -> launchGame());
        button(page, "MỞ CÀI ĐẶT MÀN HÌNH", v ->
                startActivity(new Intent(Settings.ACTION_DISPLAY_SETTINGS)));
        button(page, "MỞ TRANG THÔNG TIN GAME", v -> openGameInfo());

        TextView guide = text("\nTHIẾT LẬP GỢI Ý\n"
                + "• Đóng ứng dụng không cần thiết trước khi chơi.\n"
                + "• Chọn đồ họa thấp trong cài đặt chính thức của game nếu có.\n"
                + "• Thử giới hạn FPS ở mức máy duy trì ổn định.\n"
                + "• Tránh chơi khi pin quá thấp hoặc máy đang nóng.\n"
                + "• Không dùng RAM ảo/ứng dụng dọn RAM với kỳ vọng tăng FPS.\n\n"
                + "PLAYER FILTER\n"
                + "Ứng dụng ngoài không thể tự ẩn người lạ và giữ bạn bè trong game nếu game không cung cấp tính năng/API đó. V1.5 không chỉnh sửa APK, bộ nhớ hay lưu lượng game.",
                13, MUTED);
        guide.setPadding(dp(4), dp(14), dp(4), 0);
        page.addView(guide);

        scroll.addView(page);
        setContentView(scroll);
    }

    private void button(LinearLayout page, String label, View.OnClickListener action) {
        Button b = new Button(this);
        b.setText(label); b.setAllCaps(false); b.setOnClickListener(action);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(9); page.addView(b, p);
    }

    private boolean gameInstalled() {
        Intent launch = getPackageManager().getLaunchIntentForPackage("com.vng.playtogether");
        return launch != null;
    }

    private void launchGame() {
        Intent launch = getPackageManager().getLaunchIntentForPackage("com.vng.playtogether");
        if (launch == null) {
            Toast.makeText(this, "Không tìm thấy game theo package đã cấu hình. Hãy kiểm tra bản cài đặt.", Toast.LENGTH_LONG).show();
        } else startActivity(launch);
    }

    private void openGameInfo() {
        try {
            startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.parse("package:com.vng.playtogether")));
        } catch (Exception e) {
            Toast.makeText(this, "Không mở được trang thông tin game.", Toast.LENGTH_SHORT).show();
        }
    }

    private void refresh() {
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        ((ActivityManager)getSystemService(ACTIVITY_SERVICE)).getMemoryInfo(mi);
        long total = mi.totalMem / 1048576L, avail = mi.availMem / 1048576L;
        int battery = ((BatteryManager)getSystemService(BATTERY_SERVICE))
                .getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
        String thermal = "API không cung cấp";
        if (Build.VERSION.SDK_INT >= 29) {
            int x = ((PowerManager)getSystemService(POWER_SERVICE)).getCurrentThermalStatus();
            String[] names = {"Không xác định", "Bình thường", "Nhẹ", "Trung bình", "Nặng", "Nghiêm trọng", "Khẩn cấp"};
            if (x >= 0 && x < names.length) thermal = names[x];
        }
        String installed = gameInstalled() ? "Có thể mở từ ứng dụng" : "Không tìm thấy theo package đã cấu hình";
        report.setText("TÌNH TRẠNG THIẾT BỊ\n\n"
                + "RAM tổng: " + total + " MB\n"
                + "RAM khả dụng: " + avail + " MB\n"
                + "Pin: " + battery + "%\n"
                + "Trạng thái nhiệt Android: " + thermal + "\n"
                + "Play Together: " + installed + "\n\n"
                + "Số liệu là ảnh chụp tại thời điểm hiện tại; không phản ánh riêng mức dùng RAM của game.");
    }
}
