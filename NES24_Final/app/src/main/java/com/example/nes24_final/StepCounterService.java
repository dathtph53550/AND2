package com.example.nes24_final;

import android.app.Activity;
import android.app.Service;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.IBinder;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class StepCounterService extends Service implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor stepCounterSensor;

    private TextView tvStepCount;
    private EditText etStepGoal;
    private Button btnSetGoal;
//    private int stepGoal = 10000; // Example goal: 10,000 steps
    private int stepCount = 0;
    private int stepGoal = 1000;



    @Override
    public void onCreate() {
        super.onCreate();


        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        stepCounterSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);
        Log.d("zzzzzz", "onCreate: "+ stepCounterSensor);

        if (stepCounterSensor != null) {
            sensorManager.registerListener(this, stepCounterSensor, SensorManager.SENSOR_DELAY_UI);
        } else {
            Toast.makeText(this, "Cảm biến bộ đếm bước không khả dụng!", Toast.LENGTH_SHORT).show();
        }

        btnSetGoal.setOnClickListener(v -> {
            String goalText = etStepGoal.getText().toString();
            if (!goalText.isEmpty()) {
                stepGoal = Integer.parseInt(goalText);
                Toast.makeText(this, "Mục tiêu đã đặt: " + stepGoal, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this, stepCounterSensor);
        }
    }



    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_STEP_COUNTER) {
            stepCount = (int) event.values[0];
            if (stepCount >= stepGoal) {
                Toast.makeText(this, "Chúc Mừng !! Bạn đã hoàn thành 1000 bước chân", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}
