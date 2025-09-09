package com.example.baitaptab_ph53550;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
//        Log.d("zzzzz", "onReceive: Toi torng Receiver");
//        String chuoi_string = intent.getExtras().getString("extra");
//        Log.d("zzzzzz", "onReceive: Ban chuyen key "+ chuoi_string);
//
//        Intent intent1 = new Intent(context,Music.class);
//        intent1.putExtra("extra",chuoi_string);
//        context.startService(intent1);

        Log.d("AlarmReceiver", "onReceive: Toi trong Receiver");

        String chuoi_string = intent.getStringExtra("extra");
        Log.d("AlarmReceiver", "onReceive: Ban chuyen key " + chuoi_string);

        Intent intent1 = new Intent(context, Music.class);
        intent1.putExtra("extra", chuoi_string);
        context.startService(intent1);
    }
}
