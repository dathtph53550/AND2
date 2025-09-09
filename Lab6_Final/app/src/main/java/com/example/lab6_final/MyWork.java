package com.example.lab6_final;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class MyWork extends Worker {
    String TAG = "zzzzzzzzzzzz";
    public MyWork(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
        Log.d(TAG, "MyWorker: Khởi tạo worker...");

    }

    @NonNull
    @Override
    public Result doWork() {
        Log.d(TAG, "doWork: Bắt đầu work....");
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(getApplicationContext(), "Thiết Bị đang được sạc", Toast.LENGTH_SHORT).show();
                Log.d(TAG, "run: Đang làm việc...");
            }
        });
        return Result.success();
    }
}
