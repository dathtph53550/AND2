package com.example.lab6_final.Activity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lab6_final.ConfigNotification;
import com.example.lab6_final.ForeGround;
import com.example.lab6_final.R;

import java.util.Date;

public class ForeGroundService extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fore_ground_service);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnStart = findViewById(R.id.btnStart);
        Button btnStop = findViewById(R.id.btnStop);

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ForeGroundService.this, ForeGround.class);
                guiThongBao();
                startService(intent);

            }
        });

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ForeGroundService.this, ForeGround.class);
                stopService(intent);
            }
        });

    }

    public void guiThongBao(){

        NotificationCompat.Builder builder = new NotificationCompat.Builder(ForeGroundService.this, ConfigNotification.CHANNEL_ID)
                .setSmallIcon(R.drawable.logo)
                .setContentTitle("Service Đang Chạy")
                .setContentText("Bạn không thể tắt Notification bằng cách lướt nó")
                .setColor(Color.RED)
                .setAutoCancel(true);
        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(ForeGroundService.this);
        if(ActivityCompat.checkSelfPermission(ForeGroundService.this, Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED){
            notificationManager.notify((int)new Date().getTime(),builder.build());

        }
        else{
            ActivityCompat.requestPermissions(ForeGroundService.this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS},7979);
        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if(requestCode == 7979){
            if(grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
                    guiThongBao();
                }
            }
        }
    }
}