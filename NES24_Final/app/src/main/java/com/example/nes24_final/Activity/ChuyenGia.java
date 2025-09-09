package com.example.nes24_final.Activity;

import android.content.Intent;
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

import com.example.nes24_final.FragmentChinh.FragChuyenGiaTuVan;
import com.example.nes24_final.R;
import com.google.android.material.navigation.NavigationView;

public class ChuyenGia extends AppCompatActivity {
    DrawerLayout drawerLayout;
    Toolbar mToolbar;
    NavigationView nav;
    FragmentManager fm;
    FragChuyenGiaTuVan fragChuyenGiaTuVan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chuyen_gia);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String email = getIntent().getStringExtra("EMAIL");
        Bundle bundle = new Bundle();
        bundle.putString("EMAIL", email);


        drawerLayout = findViewById(R.id.main);
        mToolbar = findViewById(R.id.ntoolbar);
        nav = findViewById(R.id.nav_drawer);

        fm = getSupportFragmentManager();
        fragChuyenGiaTuVan = new FragChuyenGiaTuVan();



        setSupportActionBar(mToolbar);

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

        String fragmentToLoad = getIntent().getStringExtra("fragmentToLoad");
        if ("FragChuyenGiaTuVan".equals(fragmentToLoad)) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.frag_container, new FragChuyenGiaTuVan())
                    .commit();
        }

        nav.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if(menuItem.getItemId() == R.id.mnu_tuVanTamLy){
                    fragChuyenGiaTuVan.setArguments(bundle);
                    fm.beginTransaction().replace(R.id.frag_container,fragChuyenGiaTuVan).commit();
                    mToolbar.setTitle("Tư Vấn");
                }
                else if (menuItem.getItemId() == R.id.mnu_dangXuat) {
                    startActivity(new Intent(ChuyenGia.this, Login.class));
                }
                drawerLayout.close();// đóng drawer
                return true;
            }
        });



    }
}