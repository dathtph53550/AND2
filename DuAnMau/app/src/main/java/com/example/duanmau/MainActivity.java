package com.example.duanmau;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManager;

import com.example.duanmau.Fragment.QuanLyLoaiSach;
import com.example.duanmau.Fragment.QuanLySach;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {
    FragmentManager fm;
    DrawerLayout drawerLayout;
    Toolbar mToolbar;
    NavigationView nav;
    QuanLyLoaiSach quanLyLoaiSach;
    QuanLySach quanLySach;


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


        SharedPreferences sharedPreferences = getSharedPreferences("dataUser",MODE_PRIVATE);
        int role = sharedPreferences.getInt("role", -1);

        switch (role){
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            default:
                break;
        }

        //anh xa
        quanLyLoaiSach = new QuanLyLoaiSach();
        quanLySach = new QuanLySach();

        drawerLayout = findViewById(R.id.main);
        mToolbar = findViewById(R.id.toolbar);
        nav = findViewById(R.id.nav_drawer);
        setSupportActionBar(mToolbar);

        fm = getSupportFragmentManager();

        ActionBarDrawerToggle drawerToggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                mToolbar,
                R.string.chuoi_open,
                R.string.chuoi_close
        );

        drawerToggle.setDrawerIndicatorEnabled(true);
        drawerToggle.syncState();
        drawerLayout.addDrawerListener( drawerToggle );


        nav.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if(menuItem.getItemId() == R.id.mnu_qlloaisach){
                    fm.beginTransaction().replace(R.id.frag_container,quanLyLoaiSach)
                            .commit();
                } else if (menuItem.getItemId() == R.id.mnu_qsach) {
                    fm.beginTransaction().replace(R.id.frag_container,quanLySach)
                            .commit();
                }
                return true;
            }
        });
    }
}