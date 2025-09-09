package com.example.demoservice;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    DemoBoundServiceTinhTong serviceTinhTong;

    ServiceConnection sv_conn = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            DemoBoundServiceTinhTong.LocalBinder localBinder =
                    (DemoBoundServiceTinhTong.LocalBinder) service;
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {

        }
    };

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
//        // khởi động activity
//        startActivity(new Intent(this, PlayMusicActivity.class));
//        // tiếp theo vào manifest khai báo service.

        serviceTinhTong = new DemoBoundServiceTinhTong();
        Intent intentTinhTong = new Intent(this,DemoBoundServiceTinhTong.class);
        bindService(intentTinhTong,sv_conn, Context.BIND_AUTO_CREATE);
        Button btn = findViewById(R.id.btnTong);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int tong = serviceTinhTong.tong(4,7);
                Toast.makeText(MainActivity.this, "Tong la : " + tong, Toast.LENGTH_SHORT).show();
            }
        });




    }
}