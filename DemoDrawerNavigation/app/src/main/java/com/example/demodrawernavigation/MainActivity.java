package com.example.demodrawernavigation;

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

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    Toolbar mToolbar;
    NavigationView nav;
    FragmentManager fm;
    Frag01 frag01;
    Frag02 frag02;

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



        // anh xa
        drawerLayout = findViewById(R.id.main);
        mToolbar = findViewById(R.id.toolbar);
        nav = findViewById(R.id.nav_drawer);

        fm = getSupportFragmentManager();
        frag01 = new Frag01();
        frag02 = new Frag02();

        // gắn toolbar vào giao diện
        setSupportActionBar( mToolbar );

        ///--> viết code đóng mở toolbar
        ActionBarDrawerToggle drawerToggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                mToolbar,
                R.string.chuoi_open,
                R.string.chuoi_close
        );

        // vào file values/strings.xml khai báo 2 string chuoi_open, chuoi_close
// cài đặt cập nhật trạng thái đóng mở
        drawerToggle.setDrawerIndicatorEnabled(true);
        drawerToggle.syncState();
        drawerLayout.addDrawerListener( drawerToggle );

        fm.beginTransaction().replace(R.id.frag_container, frag01).commit();

        nav.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if(menuItem.getItemId() == R.id.mnu_theloai){
                    fm.beginTransaction().replace(R.id.frag_container, frag01).commit();
                    mToolbar.setTitle("Màn hình thể loại");
                }else if(menuItem.getItemId() ==R.id.mnu_sanpham){
                    fm.beginTransaction().replace(R.id.frag_container, frag02).commit();
                    mToolbar.setTitle("Màn hình Sản phẩm");
                }else if (menuItem.getItemId() == R.id.mnu_setting){
                    // có thể làm màn hình home và hiển thị ở đây
                    startActivity(new Intent(MainActivity.this, DemoBottomNavActivity.class));
                    return true;
                }
                drawerLayout.close();// đóng drawer
                return true;
            }
        });


    }
}