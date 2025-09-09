package com.example.nes24_final;

import android.app.Service;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;

public class MyServiceYoga extends Service {

    MediaPlayer myMusic;


    @Override
    public IBinder onBind(Intent intent) {
        // TODO: Return the communication channel to the service.
        throw new UnsupportedOperationException("Not yet implemented");
    }

    //khoi tao ham
    @Override
    public void onCreate() {
        super.onCreate();
        myMusic = MediaPlayer.create(MyServiceYoga.this,R.raw.nhacyoga);
        myMusic.setLooping(false); // lap lai bai hat
        setMaxVolume();

    }

    //dung de khoi dong doi tuong Service
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if(myMusic.isPlaying()){
            myMusic.pause();
        }
        else {
            myMusic.start();
        }

        if(myMusic.isLooping()){
            myMusic.setLooping(true);
        }
        else{
            myMusic.setLooping(false);
        }

        myMusic.start();
        return super.onStartCommand(intent, flags, startId);
    }

    //ham de dừng đối tượng serive

    @Override
    public void onDestroy() {
        super.onDestroy();
        myMusic.stop();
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