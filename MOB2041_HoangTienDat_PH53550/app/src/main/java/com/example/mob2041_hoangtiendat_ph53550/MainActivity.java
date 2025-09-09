package com.example.mob2041_hoangtiendat_ph53550;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.example.mob2041_hoangtiendat_ph53550.Fragment.DoiMatKhau;
import com.example.mob2041_hoangtiendat_ph53550.Fragment.QuanLyLoaiSach;
import com.example.mob2041_hoangtiendat_ph53550.Fragment.QuanLyPhieuMuon;
import com.example.mob2041_hoangtiendat_ph53550.Fragment.QuanLySach;
import com.example.mob2041_hoangtiendat_ph53550.Fragment.QuanLyThanhVien;
import com.example.mob2041_hoangtiendat_ph53550.Fragment.ThemNguoiDung;
import com.example.mob2041_hoangtiendat_ph53550.Fragment.ThongKeDoanhThu;
import com.example.mob2041_hoangtiendat_ph53550.Fragment.ThongKeTop10;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {
    DrawerLayout drawerLayout;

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
        Toolbar toolbar = findViewById(R.id.toolBar);
        FrameLayout frameLayout = findViewById(R.id.frameLayout);
        NavigationView navigationView = findViewById(R.id.navigationView);
        drawerLayout = findViewById(R.id.main);
        View headerLayout = navigationView.getHeaderView(0);
        TextView txtTen = headerLayout.findViewById(R.id.txtTen);

        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setHomeAsUpIndicator(R.drawable.ic_menu);

        Intent intent = getIntent();
        String matt = intent.getStringExtra("matt");
        Log.d("zzzzz", "onCreate: " + matt);
        Bundle bundle = new Bundle();
        bundle.putString("matt", matt);

        getSupportFragmentManager().beginTransaction().add(R.id.frameLayout,new QuanLyPhieuMuon()).commit();

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment fragment = null;
                if (item.getItemId() == R.id.mQLPhieuMuon) {
                    fragment = new QuanLyPhieuMuon();
                } else if (item.getItemId() == R.id.mQLLoaiSach) {
                    fragment = new QuanLyLoaiSach();
                } else if (item.getItemId() == R.id.mThoat) {
                    Intent intent = new Intent(MainActivity.this, DangNhap.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    return true;
                } else if (item.getItemId() == R.id.mDoiMatKhau) {
//                    showDialogDoiMatKhau();
                    fragment = new DoiMatKhau();
                    fragment.setArguments(bundle);

                } else if (item.getItemId() == R.id.mTop10) {
                    fragment = new ThongKeTop10();
                } else if (item.getItemId() == R.id.mDoanhThu) {
                    fragment = new ThongKeDoanhThu();
                } else if (item.getItemId() == R.id.mQLThanhVien) {
                    fragment = new QuanLyThanhVien();
                } else if (item.getItemId() == R.id.mQLSach) {
                    fragment = new QuanLySach();
                } else if (item.getItemId() == R.id.themNguoDung) {
                    fragment = new ThemNguoiDung();
                } else {
                    fragment = new QuanLyPhieuMuon();
                }
//                FragmentManager fragmentManager = getSupportFragmentManager();
//                fragmentManager.beginTransaction().replace(R.id.frameLayout, fragment).commit();
//                drawerLayout.closeDrawer(GravityCompat.START);
//                toolbar.setTitle(item.getTitle());
                if (fragment != null) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.frameLayout, fragment).commit();

                }
                drawerLayout.close();
                return true;
            }
        });

        SharedPreferences sharedPreferences = getSharedPreferences("THONGTIN", MODE_PRIVATE);
        String loaiTK = sharedPreferences.getString("loaitaikhoa", "");
        if (loaiTK.equals("Admin")) {
            Menu menu = navigationView.getMenu();
            menu.findItem(R.id.mDoanhThu).setVisible(true);
            menu.findItem(R.id.mTop10).setVisible(true);
        } else if (loaiTK.equals("Thuthu")) {
            Menu menu = navigationView.getMenu();
            menu.findItem(R.id.mDoanhThu).setVisible(false);
            menu.findItem(R.id.mTop10).setVisible(false);
            menu.findItem(R.id.themNguoDung).setVisible(false);
        }
        String hoten = sharedPreferences.getString("hoten", "");
        txtTen.setText("Xin chào, " + hoten);

    }

//    private void showDialogDoiMatKhau() {
//        AlertDialog.Builder builder = new AlertDialog.Builder(this);
//        LayoutInflater inflater = getLayoutInflater();
//        View view = inflater.inflate(R.layout.dialog_doimatkhau, null);
//        EditText edtPassOld = view.findViewById(R.id.edtPassOld);
//        EditText edtNewPass = view.findViewById(R.id.edtNewPass);
//        EditText edtReNewPass = view.findViewById(R.id.edtReNewPass);
//
//        builder.setView(view);
//
//        builder.setPositiveButton("Hủy", new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialogInterface, int i) {
//
//            }
//        });
//
//        builder.setNegativeButton("Cập nhật", new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialogInterface, int i) {
//                String oldPass = edtPassOld.getText().toString();
//                String newPass = edtNewPass.getText().toString();
//                String reNewPass = edtReNewPass.getText().toString();
//                if (newPass.equals(reNewPass)) {
//                    SharedPreferences sharedPreferences = getSharedPreferences("THONGTIN", MODE_PRIVATE);
//                    String matt = sharedPreferences.getString("matt", "");
//                    ThuThuDAO thuThuDAO = new ThuThuDAO(MainActivity.this);
//                    boolean check = thuThuDAO.capNhatMatKhau(matt, oldPass, newPass);
//                    if (check) {
//                        Toast.makeText(MainActivity.this, "Cập nhật mật khẩu thành công", Toast.LENGTH_SHORT).show();
//                        Intent intent = new Intent(MainActivity.this, DangNhapActivity.class);
//                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//                        startActivity(intent);
//                    } else {
//                        Toast.makeText(MainActivity.this, "Mật khẩu cũ không trùng khớp", Toast.LENGTH_SHORT).show();
//                    }
//                } else {
//                    Toast.makeText(MainActivity.this, "Mật khẩu không trùng nhau", Toast.LENGTH_SHORT).show();
//                }
//            }
//        });
//        AlertDialog alertDialog = builder.create();
//        alertDialog.show();
//    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            drawerLayout.openDrawer(GravityCompat.START);
        }
        return super.onOptionsItemSelected(item);
    }


}