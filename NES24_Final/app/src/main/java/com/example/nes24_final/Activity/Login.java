package com.example.nes24_final.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.nes24_final.Adapter.PhanQuyenAdapter;
import com.example.nes24_final.DAO.NguoiDungDao;
import com.example.nes24_final.DTO.PhanQuyen;
import com.example.nes24_final.R;

import java.util.ArrayList;

public class Login extends AppCompatActivity {
    PhanQuyenAdapter adapterPhanQuyen;
    Spinner spnQuyen;
    ArrayList<PhanQuyen> listQuyen;
    String tenQuyenLogin;


    NguoiDungDao nguoiDungDao;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spnQuyen = findViewById(R.id.spnQuyen);
        EditText edtUser = findViewById(R.id.edtUser);
        EditText edtPass = findViewById(R.id.edtPass);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView forGotPass = findViewById(R.id.forgotPass);

        listQuyen = new ArrayList<>();
        //list spinner
        listQuyen.add(new PhanQuyen(R.drawable.user_gear,"Admin"));
        listQuyen.add(new PhanQuyen(R.drawable.name,"User"));
        listQuyen.add(new PhanQuyen(R.drawable.leader,"Chuyên Gia"));
        adapterPhanQuyen = new PhanQuyenAdapter(this,listQuyen);
        spnQuyen.setAdapter(adapterPhanQuyen);





        nguoiDungDao = new NguoiDungDao(Login.this);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = edtUser.getText().toString();
                String pass = edtPass.getText().toString();

                if(tenQuyenLogin.equals("User")){
                    tenQuyenLogin = "Người Dùng";
                }
                else if(tenQuyenLogin.equals("Admin")){
                    tenQuyenLogin = "Admin";
                }
                else if(tenQuyenLogin.equals("Chuyên Gia")){
                    tenQuyenLogin = "Chuyên Gia";
                }


                boolean check = nguoiDungDao.checkLogin(user,pass,tenQuyenLogin);
                if(check){
                    Toast.makeText(Login.this, "Đăng Nhập Thành Công !!", Toast.LENGTH_SHORT).show();
                    if(tenQuyenLogin.equals("Người Dùng")){
                        Intent intent = new Intent(Login.this,User.class);
                        intent.putExtra("EMAIL",user);
                        startActivity(intent);
                    }
                    else if(tenQuyenLogin.equals("Người Dùng")){
                        startActivity(new Intent(Login.this,Admin.class));
                    }
                    else{
                        Intent intent = new Intent(Login.this,ChuyenGia.class);
                        intent.putExtra("EMAIL",user);
                        startActivity(intent);
                    }
                }
                else {
                    Toast.makeText(Login.this, "Đăng Nhập Không thành công hoặc Quyền không phù hợp", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Login.this, Register.class));
            }
        });

        //spn
        spnQuyen.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                tenQuyenLogin = listQuyen.get(position).getTenQuyen();
                Log.d("zzzzzzz", "onItemSelected: " + tenQuyenLogin);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }
}