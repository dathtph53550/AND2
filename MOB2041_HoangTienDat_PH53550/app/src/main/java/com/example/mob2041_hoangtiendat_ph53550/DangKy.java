package com.example.mob2041_hoangtiendat_ph53550;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mob2041_hoangtiendat_ph53550.DAO.ThuThuDAO;
import com.example.mob2041_hoangtiendat_ph53550.Models.ThuThu;

public class DangKy extends AppCompatActivity {
    ThuThuDAO thuThuDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dang_ky);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtPass = findViewById(R.id.edtPass);
        EditText edtRe_pass = findViewById(R.id.edtRe_pass);
        EditText edtFullname = findViewById(R.id.edtFullname);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnBack = findViewById(R.id.btnBack);

        thuThuDAO = new ThuThuDAO(this);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DangKy.this, DangNhap.class));
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //
                String pass = edtPass.getText().toString();
                String re_pass = edtRe_pass.getText().toString();


                if( !pass.equals(re_pass)){
                    Toast.makeText(DangKy.this, "Mat khau khong trung nhau", Toast.LENGTH_SHORT).show();
                }
                else {
                    String user = edtEmail.getText().toString();
                    String name = edtFullname.getText().toString();

                    if(!isValidEmail(user)){
                        Toast.makeText(DangKy.this, "Vui lòng nhập đúng định dạng email", Toast.LENGTH_SHORT).show();
                        return;
                    }


                    ThuThu tt = new ThuThu(user,name,pass);
                    boolean check = thuThuDAO.dangKyTaiKhoan(tt);
                    if(check){
                        Toast.makeText(DangKy.this, "Đăng Ký Thành Công !!", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(DangKy.this, DangNhap.class));
                    }
                    else {
                        Toast.makeText(DangKy.this, "Đăng Ký Thất Bại !!", Toast.LENGTH_SHORT).show();
                    }


                }
            }
        });

    }

    public boolean isValidEmail(String email) {
            String emailPattern = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
            return email.matches(emailPattern);
        }
}