package com.example.demodrawernavigation;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.gms.fitness.Fitness;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Field;
import com.google.android.gms.fitness.request.SensorRequest;

import java.util.concurrent.TimeUnit;

public class Frag02 extends Fragment implements SensorEventListener {

    private SensorManager sensorManager;
    private TextView tvStepCount;
    private EditText etStepGoal;
    private Button btnSetGoal;
    private int stepGoal = 0;
    private int currentSteps = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.layout_frag02, container, false);

        tvStepCount = view.findViewById(R.id.tvStepCount);
        etStepGoal = view.findViewById(R.id.etStepGoal);
        btnSetGoal = view.findViewById(R.id.btnSetGoal);

        sensorManager = (SensorManager) getActivity().getSystemService(Context.SENSOR_SERVICE);
        Sensor stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);

        if (stepSensor != null) {
            sensorManager.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_UI);
        } else {
            Toast.makeText(getActivity(), "Cảm biến bước chân không khả dụng!", Toast.LENGTH_SHORT).show();
        }

        btnSetGoal.setOnClickListener(v -> {
            String goalText = etStepGoal.getText().toString();
            if (!goalText.isEmpty()) {
                stepGoal = Integer.parseInt(goalText);
                Toast.makeText(getActivity(), "Mục tiêu đã đặt: " + stepGoal, Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }


    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_STEP_COUNTER) {
            currentSteps = (int) event.values[0];
            tvStepCount.setText("Đếm bước chân: " + currentSteps);

            if (stepGoal > 0 && currentSteps >= stepGoal) {
                Toast.makeText(getActivity(), "Đã đạt mục tiêu!", Toast.LENGTH_SHORT).show();
                // Có thể thêm logic để dừng đếm hoặc thông báo người dùng bằng cách khác.
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

    @Override
    public void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onResume() {
        super.onResume();
        Sensor stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);
        if (stepSensor != null) {
            sensorManager.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_UI);
        }
    }
}
