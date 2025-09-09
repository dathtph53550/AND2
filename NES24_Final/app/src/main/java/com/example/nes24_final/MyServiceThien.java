package com.example.nes24_final;

import android.app.Service;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;

public class MyServiceThien extends Service {

    MediaPlayer myMusic;

    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public void onCreate() {
        super.onCreate();
        myMusic = MediaPlayer.create(MyServiceThien.this, R.raw.suynghi);
        myMusic.setLooping(true); // lap lai bai hat
        setMaxVolume();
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
            Log.e("MyService", "Failed to set max volume", e);
        }
    }
}