package com.example.duanmau;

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

import com.example.duanmau.DAO.NguoiDungDAO;
import com.example.duanmau.DTO.NguoiDung;

public class Register extends AppCompatActivity {

    NguoiDungDAO nguoiDungDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtPass = findViewById(R.id.edtPass);
        EditText edtRe_pass = findViewById(R.id.edtRe_pass);
        EditText edtFullname = findViewById(R.id.edtFullname);
        EditText edtSDT = findViewById(R.id.edtSDT);
        EditText edtDiaChi = findViewById(R.id.edtDiaChi);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnBack = findViewById(R.id.btnBack);

        nguoiDungDAO = new NguoiDungDAO(this);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Register.this, Login.class));
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //
                String pass = edtPass.getText().toString();
                String re_pass = edtRe_pass.getText().toString();

                if( !pass.equals(re_pass)){
                    Toast.makeText(Register.this, "Mat khau khong trung nhau", Toast.LENGTH_SHORT).show();
                }
                else {
                    String user = edtEmail.getText().toString();
                    String name = edtFullname.getText().toString();
                    String sdt = edtSDT.getText().toString();
                    String diaChi = edtDiaChi.getText().toString();

                    if(nguoiDungDAO.checkEmail(user)){
                        NguoiDung nd = new NguoiDung(name,sdt,diaChi,user,pass);
                        boolean check = nguoiDungDAO.dangKyTaiKhoan(nd);
                        if(check){
                            Toast.makeText(Register.this, "Đăng Ký Thành Công !!", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(Register.this, Login.class));
                        }
                        else {
                            Toast.makeText(Register.this, "Đăng Ký Thất Bại !!", Toast.LENGTH_SHORT).show();
                        }
                    }
                    else{
                        Toast.makeText(Register.this, "Tên Đăng Nhập đã tồn tại !!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}