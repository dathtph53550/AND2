package com.example.demoservice;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;

public class DemoBoundServiceTinhTong extends Service {

    IBinder iBinder = new LocalBinder();
    public DemoBoundServiceTinhTong() {

    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    public int tong(int a,int b){
        int t = a + b;
        return t;
    }

    public class LocalBinder extends Binder {
            LocalBinder getLocalBinder(){
            return LocalBinder.this; // phương thức khởi tạo khi client gọi tới các phương thức của service
        }
    }

}