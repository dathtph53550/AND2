package com.example.lab6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.work.Constraints;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;

public class WorkManeger extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_work_maneger);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Constraints constraints = new Constraints.Builder()
                .setRequiresCharging(true).build();
        WorkRequest myWorkRequest = new OneTimeWorkRequest.Builder(MyWorker.class)
                .setConstraints(constraints).build();

        WorkManager.getInstance(getApplicationContext()).enqueue(myWorkRequest);
        Button btn = findViewById(R.id.btn);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Constraints constraints = new Constraints.Builder()
                        .setRequiresCharging(true).build();
                WorkRequest myWorkRequest = new OneTimeWorkRequest.Builder(MyWorker.class)
                        .setConstraints(constraints).build();

                WorkManager.getInstance(getApplicationContext()).enqueue(myWorkRequest);
            }
        });
    }
}