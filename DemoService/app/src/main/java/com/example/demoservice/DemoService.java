package com.example.demoservice;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.provider.Settings;
import android.util.Log;

import androidx.annotation.Nullable;

public class DemoService extends Service {
    String TAG = "zzzzzzzz";
    MediaPlayer player;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        Log.d(TAG, "onBind: Gắn service .... ");
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
//    bỏ đi    return super.onStartCommand(intent, flags, startId);
        Log.d(TAG, "onStartCommand: Bắt đầu chạy công việc...");
        Log.d(TAG, "onStartCommand: Chạy nhạc chuông...");




        // ghi chú và cải tiến
//        player = MediaPlayer.create(getApplicationContext(),
//                Settings.System.DEFAULT_RINGTONE_URI);
//        player.setLooping(true); // chạy lặp lại nhiều lần
//        player.start();// bắt đầu chạy nhạc

        // sau 1 phút thì dừng Service
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                player = MediaPlayer.create(getApplicationContext(),
                Settings.System.DEFAULT_RINGTONE_URI);
                player.setLooping(true); // chạy lặp lại nhiều lần
                player.start();// bắt đầu chạy nhạc

                // tạm dừng luồng này để đợi sau x giây sẽ dừng service
                try {
                    Thread.sleep(60000); // 1 phut'
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                // đến dưới này là hết 1 phút
                player.stop();
                //dừng Serivice
                stopSelf();
            }
        });
        thread.start(); // chạy luồng


        return  START_NOT_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Hủy service !!!");
    }

}
