package com.example.nes24_final.Activity;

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

import com.example.nes24_final.DAO.NguoiDungDao;
import com.example.nes24_final.R;

public class Register extends AppCompatActivity {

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
        EditText edtUser = findViewById(R.id.edtUser);
        EditText edtPass = findViewById(R.id.edtPass);
        EditText edtRe_pass = findViewById(R.id.edtRe_pass);
        EditText edtFullname = findViewById(R.id.edtFullname);
        Button btnDangKy = findViewById(R.id.btnRegister);
        Button btnBack = findViewById(R.id.btnBack);

        NguoiDungDao nguoiDungDao = new NguoiDungDao(this);

        btnDangKy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = edtUser.getText().toString();
                String pass = edtPass.getText().toString();
                String re_pass = edtRe_pass.getText().toString();
                String fullname = edtFullname.getText().toString();
                int role = 0;

                if(user.trim().isEmpty()){
                    Toast.makeText(Register.this, "Chưa nhập Username", Toast.LENGTH_SHORT).show();
                }else if(pass.trim().isEmpty() || re_pass.trim().isEmpty()){
                    Toast.makeText(Register.this, "Chưa nhập Pass và Re-Pass", Toast.LENGTH_SHORT).show();
                }
                else if(!pass.equals(re_pass)){
                    Toast.makeText(Register.this, "Mật khẩu không trùng kớp !!", Toast.LENGTH_SHORT).show();
                }else if(fullname.length() < 1){
                    Toast.makeText(Register.this, "Username phải có > 1 ký tự", Toast.LENGTH_SHORT).show();
                }
                else{
                    if(isValidEmail(user)){
                        role = 0;
                        boolean check = nguoiDungDao.register(fullname,user,pass,role);
                        if(check){
                            Toast.makeText(Register.this, "Đăng Ký Thành Công", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(Register.this, Login.class));
                        }
                        else{
                            Toast.makeText(Register.this, "Đăng Ký chưa thành công ", Toast.LENGTH_SHORT).show();
                        }
                    }else if(isValidAdmin(user)){
                        role = 1;
                        boolean check = nguoiDungDao.register(fullname,user,pass,role);
                        if(check){
                            Toast.makeText(Register.this, "Đăng Ký Thành Công", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(Register.this,Login.class));
                        }
                        else{
                            Toast.makeText(Register.this, "Đăng Ký chưa thành công ", Toast.LENGTH_SHORT).show();
                        }
                    }
                    else if(isValidChuyenGia(user)){
                        role = 2;
                        boolean check = nguoiDungDao.register(fullname,user,pass,role);
                        if(check){
                            Toast.makeText(Register.this, "Đăng Ký Thành Công", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(Register.this,Login.class));
                        }
                        else{
                            Toast.makeText(Register.this, "Đăng Ký chưa thành công ", Toast.LENGTH_SHORT).show();
                        }
                    }
                    else {
                        Toast.makeText(Register.this, "Vui lòng nhập đúng định dạng Email", Toast.LENGTH_SHORT).show();
                    }


                }
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Register.this,Login.class));
            }
        });

    }

    public boolean isValidEmail(String email) {
        String emailPattern = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
        return email.matches(emailPattern);
    }

    public boolean isValidAdmin(String email) {
        String emailPattern = "^[a-zA-Z0-9._%+-]+@admin\\.com$";
        return email.matches(emailPattern);
    }

    public boolean isValidChuyenGia(String email) {
        String emailPattern = "^[a-zA-Z0-9._%+-]+@chuyengia\\.com$";
        return email.matches(emailPattern);
    }
}