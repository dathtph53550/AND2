package com.example.lab6_final.Activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.work.Constraints;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;

import com.example.lab6_final.MyWork;
import com.example.lab6_final.R;

import java.util.concurrent.TimeUnit;

public class WorkManager extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_work_manager);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btn = findViewById(R.id.btn);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Constraints constraints = new Constraints.Builder()
//                        .setRequiresCharging(true).build();
//                WorkRequest myWorkRequest = new OneTimeWorkRequest.Builder(MyWork.class)
//                        .setConstraints(constraints).build();
//
//                androidx.work.WorkManager.getInstance(WorkManager.this).enqueue(myWorkRequest);
                Constraints constraints = new Constraints.Builder()
                        .setRequiredNetworkType(NetworkType.CONNECTED).build();

                WorkRequest request = new OneTimeWorkRequest.Builder(MyWork.class)
                        .setConstraints(constraints)
                        .build();

                androidx.work.WorkManager.getInstance(getApplicationContext()).enqueue(request);

            }
        });
    }
}