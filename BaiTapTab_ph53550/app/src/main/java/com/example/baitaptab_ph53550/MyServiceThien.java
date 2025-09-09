package com.example.baitaptab_ph53550;

import android.app.Service;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;

public class MyServiceThien extends Service {
    private MediaPlayer myMusic;

    @Override
    public IBinder onBind(Intent intent) {
        // Không hỗ trợ binding trong dịch vụ này
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        myMusic = MediaPlayer.create(this, R.raw.suynghi);
        if (myMusic != null) {
            myMusic.setLooping(true);
            setMaxVolume();
        } else {
            Log.e("MyServiceThien", "MediaPlayer không thể khởi tạo.");
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (myMusic != null) {
            if (myMusic.isPlaying()) {
                myMusic.pause();
            } else {
                myMusic.start();
            }
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (myMusic != null) {
            myMusic.stop();
            myMusic.release();
            myMusic = null;
        }
    }

    private void setMaxVolume() {
        try {
            AudioManager audioManager = (AudioManager) getSystemService(AUDIO_SERVICE);
            if (audioManager != null) {
                int maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
                audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, maxVolume, 0);
            }
        } catch (Exception e) {
            Log.e("MyServiceThien", "Failed to set max volume", e);
        }
    }
}
