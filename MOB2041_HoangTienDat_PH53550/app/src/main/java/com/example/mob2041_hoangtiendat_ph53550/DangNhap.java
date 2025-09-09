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

public class DangNhap extends AppCompatActivity {

    ThuThuDAO thuThuDAO;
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
        thuThuDAO = new ThuThuDAO(this);
        EditText edtUser = findViewById(R.id.edtUser);
        EditText edtPass = findViewById(R.id.edtPass);
        Button btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = edtUser.getText().toString();
                String pass = edtPass.getText().toString();

                boolean check = thuThuDAO.checkDangNhap(user,pass);
                if(check){
                    Intent intent = new Intent(DangNhap.this, MainActivity.class);
                    intent.putExtra("matt",user);
                    startActivity(intent);
                }else {
                    Toast.makeText(DangNhap.this, "TaiKhoan , MatKhau SAI", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
}