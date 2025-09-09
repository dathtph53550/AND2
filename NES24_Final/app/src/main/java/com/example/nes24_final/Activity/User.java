package com.example.nes24_final.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Toast;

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

import com.example.nes24_final.Adapter.AdapterThongTinCaNhan;
import com.example.nes24_final.DAO.ThongTinDAO;
import com.example.nes24_final.DTO.ThongTin;
import com.example.nes24_final.FragmentChinh.FragAnUong;
import com.example.nes24_final.FragmentChinh.FragCollectionVanDong;
import com.example.nes24_final.FragmentChinh.FragGiacNgu;
import com.example.nes24_final.FragmentChinh.FragThienYoga;
import com.example.nes24_final.FragmentChinh.FragThongTinCaNhan;
import com.example.nes24_final.FragmentChinh.FragTrangChu;
import com.example.nes24_final.FragmentChinh.FragTuVanTamLy;
import com.example.nes24_final.FragmentChinh.FragVietBietOn;
import com.example.nes24_final.FragmentCon.FragGuiTuVan;
import com.example.nes24_final.R;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class User extends AppCompatActivity {

    DrawerLayout drawerLayout;
    Toolbar mToolbar;
    NavigationView nav;
    FragmentManager fm;
    FragVietBietOn fragVietBietOn;
    FragCollectionVanDong fragCollectionVanDong;
    FragThongTinCaNhan fragThongTinCaNhan;
    FragThienYoga fragThienYoga;
    FragAnUong fragAnUong;
    FragTrangChu fragTrangChu;
    FragGiacNgu fragGiacNgu;
    FragTuVanTamLy fragTuVanTamLy;
    FragGuiTuVan fragGuiTuVan;

    AdapterThongTinCaNhan adapterThongTinCaNhan;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String email = getIntent().getStringExtra("EMAIL");
        Bundle bundle = new Bundle();
        bundle.putString("EMAIL", email);






        // anh xa
        drawerLayout = findViewById(R.id.main);
        mToolbar = findViewById(R.id.toolbar);
        nav = findViewById(R.id.nav_drawer);

        fm = getSupportFragmentManager();
        fragVietBietOn = new FragVietBietOn();
        fragCollectionVanDong = new FragCollectionVanDong();
        fragThienYoga = new FragThienYoga();
        fragThongTinCaNhan = new FragThongTinCaNhan();
        fragAnUong = new FragAnUong();
        fragTrangChu = new FragTrangChu();
        fragGiacNgu = new FragGiacNgu();
        fragTuVanTamLy = new FragTuVanTamLy();
        fragGuiTuVan = new FragGuiTuVan();
        //gan toolbar
        setSupportActionBar(mToolbar);

        ///--> viết code đóng mở toolbar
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
                if(menuItem.getItemId() == R.id.mnu_vietBietOn){
                    fm.beginTransaction().replace(R.id.frag_container, fragVietBietOn).commit();
                    mToolbar.setTitle("Viết Biết Ơn");
                }
                else if(menuItem.getItemId() == R.id.mnu_vanDong){
                    fm.beginTransaction().replace(R.id.frag_container,fragCollectionVanDong).commit();
                    mToolbar.setTitle("Vận Động");
                } else if (menuItem.getItemId() == R.id.mnu_thienYoga) {
                    fm.beginTransaction().replace(R.id.frag_container,fragThienYoga).commit();
                    mToolbar.setTitle("Thiện Và Yoga");
                } else if (menuItem.getItemId() == R.id.mnu_thongTinCaNhan) {
                    fragThongTinCaNhan.setArguments(bundle);
                    Log.d("bundle", "onNavigationItemSelected: "+ bundle);
                    fm.beginTransaction().replace(R.id.frag_container,fragThongTinCaNhan).commit();
                    mToolbar.setTitle("Thông Tin Cá Nhân");
                }
                else if(menuItem.getItemId() == R.id.mnu_AnUong){
                    fragAnUong.setArguments(bundle);
                    fm.beginTransaction().replace(R.id.frag_container,fragAnUong).commit();
                    mToolbar.setTitle("Ăn Uống");
                }
                else if (menuItem.getItemId() == R.id.mnu_congViec){
                    fragTrangChu.setArguments(bundle);
                    fm.beginTransaction().replace(R.id.frag_container,fragTrangChu).commit();
                    mToolbar.setTitle("Thêm Công Việc");
                } else if (menuItem.getItemId() == R.id.mnu_giacNgu) {
                    fm.beginTransaction().replace(R.id.frag_container,fragGiacNgu).commit();
                    mToolbar.setTitle("Giấc Ngủ");
                } else if (menuItem.getItemId() == R.id.mnu_tuVanTamLy) {
                    fragGuiTuVan.setArguments(bundle);
                    fm.beginTransaction().replace(R.id.frag_container,fragGuiTuVan).commit();
                    mToolbar.setTitle("Tư Vấn Tâm Lý");
                } else if (menuItem.getItemId() == R.id.mnu_dangXuat) {
                    startActivity(new Intent(User.this, Login.class));
                }
                drawerLayout.close();// đóng drawer
                return true;
            }
        });
    }
}