package com.example.demonotify;

import android.Manifest;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btn = findViewById(R.id.btn_notify);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // goi ham gui thong bao
                GuiThongBao();
            }
        });
    }

    void GuiThongBao() {
        //Khai bao Intent để chạy activity MSG khi người dùng bấm vào
        Intent intentDemo = new Intent(getApplicationContext(), MsgActivity.class);
        // tạo biến cờ xác định phạm vi hoạt đông
        intentDemo.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        //gửi dư liệu vào iNtent để tỏn activity MSG nhận dữ liệu
        intentDemo.putExtra("dulieu", "Nội dung gửi từ màn NotyfiMSG");
        // tạo stack để chứa các Activity
        TaskStackBuilder stackBuilder = TaskStackBuilder.create(MainActivity.this);
        stackBuilder.addNextIntentWithParentStack(intentDemo);
        //lấy pendingIntent để gửi Notify
        PendingIntent pendingIntent = stackBuilder.getPendingIntent(0,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Bitmap anh = BitmapFactory.decodeResource(getResources(), R.drawable.pic1);

        //khởi tạo Layout cho notify
        Notification custemNotify = new Notification.Builder(
                MainActivity.this, NotifyConfig.CHANEL_ID
        )
                .setSmallIcon(android.R.drawable.ic_delete)
                .setContentTitle("Tiêu đề thông báo")
                .setContentText("Nôi dung thôgn bấo, bấm vào sẽ gọi Activity MSG")
                .setContentIntent(pendingIntent) // cho phép gọi Activity
                .setStyle(new Notification.BigPictureStyle().bigPicture(anh).bigLargeIcon(anh))
                .setLargeIcon(anh)
                .setColor(Color.RED)
                .build();
        // khởi tạo trình quản lú notify
        NotificationManagerCompat notificationManagerCompat =
                NotificationManagerCompat.from(MainActivity.this);
        // Kiểm tra quyền gửi thông báo đã được cấp hay chưa
        if (ActivityCompat.checkSelfPermission(MainActivity.this,
                Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            //chưa được cấp quyền
            ActivityCompat.requestPermissions(MainActivity.this,
                    new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                    999);

            // thoát khơi rhamf
            return;
        } else {
            // đã cấp quyền
            int id_notify = (int) new Date().getTime(); // tạo chuỗi số tránh trùng
            // hiển thị notify
            notificationManagerCompat.notify(id_notify, custemNotify);

        }

    }
}