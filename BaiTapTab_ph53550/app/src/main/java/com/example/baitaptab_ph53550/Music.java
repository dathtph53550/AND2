package com.example.baitaptab_ph53550;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;

public class Music extends Service {

    MediaPlayer mediaPlayer;
    boolean isPrepared;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        String nhan_key = intent.getStringExtra("extra");
        Log.d("MusicService", "onStartCommand: Nhan Key " + nhan_key);

        if (nhan_key != null && nhan_key.equals("on")) {
            if (mediaPlayer == null) {
                mediaPlayer = MediaPlayer.create(this, R.raw.nhacyoga);
                mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mp) {
                        isPrepared = true;
                        mp.start();
                        Log.d("MusicService", "MediaPlayer started");
                    }
                });
                mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                    @Override
                    public boolean onError(MediaPlayer mp, int what, int extra) {
                        Log.e("MusicService", "MediaPlayer error: " + what + ", " + extra);
                        isPrepared = false;
                        return false;
                    }
                });
                isPrepared = false;
                mediaPlayer.prepareAsync();
            } else if (isPrepared) {
                mediaPlayer.start();
                Log.d("MusicService", "MediaPlayer already prepared, started");
            }
        } else if (nhan_key != null && nhan_key.equals("off")) {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
                mediaPlayer.reset();
                mediaPlayer.release();
                mediaPlayer = null;
                isPrepared = false;
                Log.d("MusicService", "MediaPlayer stopped and released");
            }
        }

        Log.d("MusicService", "onStartCommand: Toi trong Music");
        return START_NOT_STICKY;
    }
}
