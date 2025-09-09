package com.example.duanmau;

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

import com.example.duanmau.mahinhnav.DangXuat;
import com.example.duanmau.mahinhnav.DoanhThu;
import com.example.duanmau.mahinhnav.DoiMatKhau;
import com.example.duanmau.mahinhnav.QuanLyLoaiSach;
import com.example.duanmau.mahinhnav.QuanLyPhieuMuon;
import com.example.duanmau.mahinhnav.QuanLySach;
import com.example.duanmau.mahinhnav.QuanLyThanhVien;
import com.example.duanmau.mahinhnav.ThemNguoiDung;
import com.example.duanmau.mahinhnav.Top10Sach;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    Toolbar toolbar;
    NavigationView navigationView;
    QuanLyPhieuMuon quanLyPhieuMuon;
    QuanLyLoaiSach quanLyLoaiSach;
    QuanLySach quanLySach;
    QuanLyThanhVien quanLyThanhVien;
    Top10Sach top10;
    DoanhThu doanhThu;
    ThemNguoiDung themNguoiDung;
    DoiMatKhau doiMatKhau;
    DangXuat dangXuat;
    FragmentManager fm;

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
        drawerLayout = findViewById(R.id.main);
        toolbar = findViewById(R.id.toolbar_view);
        navigationView = findViewById(R.id.navigation_view);
        setSupportActionBar(toolbar);

        ActionBarDrawerToggle actionBarDrawerToggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.chuoi_open,
                R.string.chuoi_close
        );
        actionBarDrawerToggle.setDrawerIndicatorEnabled(true);
        actionBarDrawerToggle.syncState();
        drawerLayout.addDrawerListener(actionBarDrawerToggle);


        fm = getSupportFragmentManager();
        quanLyPhieuMuon = new QuanLyPhieuMuon();
        quanLyLoaiSach = new QuanLyLoaiSach();
        quanLySach = new QuanLySach();
        quanLyThanhVien = new QuanLyThanhVien();
        top10 = new Top10Sach();
        doanhThu = new DoanhThu();
        themNguoiDung = new ThemNguoiDung();
        doiMatKhau = new DoiMatKhau();
        dangXuat = new DangXuat();

        fm.beginTransaction().replace(R.id.fragment_layout, quanLyPhieuMuon).commit();

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                if (item.getItemId() == R.id.mnu_qlphheumuon) {
                    fm.beginTransaction().replace(R.id.fragment_layout, quanLyPhieuMuon).commit();
                    toolbar.setTitle("Quản lý phiếu mượn");
                } else if (item.getItemId() == R.id.mnu_qlloaisach) {
                    fm.beginTransaction().replace(R.id.fragment_layout, quanLyLoaiSach).commit();
                    toolbar.setTitle("Quản lý loại sách");
                } else if (item.getItemId() == R.id.mnu_qsach) {
                    fm.beginTransaction().replace(R.id.fragment_layout, quanLySach).commit();
                    toolbar.setTitle("Quản lý sách");
                } else if (item.getItemId() == R.id.mnu_qlThanhVien) {
                    fm.beginTransaction().replace(R.id.fragment_layout, quanLyThanhVien).commit();
                    toolbar.setTitle("Quản lý thành viên");
                } else if (item.getItemId() == R.id.mnu_top10) {
                    fm.beginTransaction().replace(R.id.fragment_layout, top10).commit();
                    toolbar.setTitle("Top 10 sách");
                } else if (item.getItemId() == R.id.mnu_doanhthu) {
                    fm.beginTransaction().replace(R.id.fragment_layout, doanhThu).commit();
                    toolbar.setTitle("Doanh thu");
                } else if (item.getItemId() == R.id.mnu_themnguoidung) {
                    fm.beginTransaction().replace(R.id.fragment_layout, themNguoiDung).commit();
                    toolbar.setTitle("Thêm người dùng");
                } else if (item.getItemId() == R.id.mnu_doimk) {
                    fm.beginTransaction().replace(R.id.fragment_layout, doiMatKhau).commit();
                    toolbar.setTitle("Đổi mật khẩu");
                } else if (item.getItemId() == R.id.mnu_dangxuat) {
                    fm.beginTransaction().replace(R.id.fragment_layout, dangXuat).commit();
                    toolbar.setTitle("Đăng xuất");
                }
                drawerLayout.closeDrawers();

                return true;
            }
        });

    }
}