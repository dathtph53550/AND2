package com.example.thithu2_thayson;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.thithu2_thayson.Fragment.FragmentDanhSach;
import com.example.thithu2_thayson.Fragment.FragmentThongTin;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {
    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        bottomNav = findViewById(R.id.bottomnav);

        getSupportFragmentManager().beginTransaction()
                .add(R.id.frag_container,new FragmentThongTin())
                .commit();

        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment fr;
                if(item.getItemId() == R.id.mnu_thongtin){
                    fr = new FragmentThongTin();
                } else {
                    fr = new FragmentDanhSach();
                }

                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.frag_container,fr)
                        .commit();
                return true;
            }
        });
    }
}