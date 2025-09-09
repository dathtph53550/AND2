package com.example.lab6_final;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class BackGround extends Service {
    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Toast.makeText(this, "Service Start", Toast.LENGTH_SHORT).show();

        try {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    Toast.makeText(BackGround.this, "Đang chuyển", Toast.LENGTH_SHORT).show();
                    Intent wbinintent = new Intent(Intent.ACTION_VIEW);
                    wbinintent.setData(Uri.parse("https://ap.poly.edu.vn/login"));
                    wbinintent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(wbinintent);
                    stopSelf();
                }
            },1000);

        }catch (Exception e){
            Toast.makeText(this, "Lỗi chuyển qua Website", Toast.LENGTH_SHORT).show();
            stopSelf();
        }
        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "Destroy Service", Toast.LENGTH_SHORT).show();
    }
}
