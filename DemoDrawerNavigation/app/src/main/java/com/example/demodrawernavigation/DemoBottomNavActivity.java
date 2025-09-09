package com.example.demodrawernavigation;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class DemoBottomNavActivity extends AppCompatActivity {

    BottomNavigationView bottomNav01;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_demo_bottom_nav);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        bottomNav01 = findViewById(R.id.bottom_nav01);

        getSupportFragmentManager().beginTransaction()
                .add(R.id.frag_container002,new Frag01())
                .commit();
        bottomNav01.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment fr;
                if(item.getItemId() == R.id.home01){
                    finish();
                    return true;
                }
                else if(item.getItemId() == R.id.chat){
                    fr = new Frag01();
                }
                else{
                    fr = new Frag02();
                }

                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.frag_container002,fr)
                        .commit();
                return true;
            }
        });
    }
}