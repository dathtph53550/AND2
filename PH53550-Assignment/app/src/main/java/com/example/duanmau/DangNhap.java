package com.example.duanmau;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.duanmau.DAO.ThuThuDAO;
import com.example.duanmau.DTO.ThuThuDTO;

public class DangNhap extends AppCompatActivity {

    EditText taikhoan;
    EditText matkhaukkk;
    Button btnDangNhap;
    ThuThuDAO thuThuDAO;
    String TAG = "DangNhap";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dang_nhap);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        taikhoan = findViewById(R.id.txuser_dn);
        matkhaukkk = findViewById(R.id.txtPass_dn);
        btnDangNhap = findViewById(R.id.btnDangNhap);
        thuThuDAO = new ThuThuDAO(this);

        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String matt = taikhoan.getText().toString();
                String matkhau = matkhaukkk.getText().toString();
                Log.d(TAG, "Attempting login with MaTT: " + matt + " and MatKhau: " + matkhau);

                ThuThuDTO checklogin = thuThuDAO.checklogin(matt, matkhau);
                Log.d(TAG, "checklogin result: " + checklogin);

                if (checklogin != null) {
                    startActivity(new Intent(DangNhap.this, MainActivity.class));
                    Toast.makeText(DangNhap.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(DangNhap.this, "Đăng nhập không thành công", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
