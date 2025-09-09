package com.example.nes_24;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.nes_24.Adapter.PhanQuyenAdapter;
import com.example.nes_24.Model.PhanQuyen;

import java.util.ArrayList;

public class Register extends AppCompatActivity {

    PhanQuyenAdapter adapter;
    Spinner spnQuyen;
    String tenQuyen;
    ArrayList<PhanQuyen> listQuyen;
    String TAG = "zzzzzzzzz";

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
        spnQuyen = findViewById(R.id.spnQuyen);
        listQuyen = new ArrayList<>();
        //list spinner
        listQuyen.add(new PhanQuyen(R.drawable.user_gear,"Admin"));
        listQuyen.add(new PhanQuyen(R.drawable.name,"User"));
        listQuyen.add(new PhanQuyen(R.drawable.leader,"Chuyên Gia"));
        adapter = new PhanQuyenAdapter(this,listQuyen);
        spnQuyen.setAdapter(adapter);
        //anh xa
        EditText edtUser = findViewById(R.id.edtUser);
        EditText edtPass = findViewById(R.id.edtPass);
        EditText edtRe_pass = findViewById(R.id.edtRe_pass);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnBack = findViewById(R.id.btnBack);
        //chon spn
        spnQuyen.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                tenQuyen = listQuyen.get(position).getTenQuyen();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = edtUser.getText().toString();
                String pass = edtPass.getText().toString();
                String re_pass = edtRe_pass.getText().toString();

                if(user.trim().isEmpty()) {
                    edtUser.setError("Chưa Nhập User");
                }
                else if (pass.trim().isEmpty()){
                    edtPass.setError("Chưa nhập Pass");
                }
                else if(re_pass.trim().isEmpty()){
                    edtRe_pass.setError("Chưa nhập Re_Pass");
                }
                else if(!re_pass.equals(pass)){
                    Toast.makeText(Register.this, "Mật khẩu không trùng khớp", Toast.LENGTH_SHORT).show();
                }
                else {
                    if(tenQuyen.equals("Admin")){
                        Intent i = new Intent();
                        i.putExtra("user",user);
                        i.putExtra("pass",pass);
                        i.putExtra("quyen",tenQuyen);
                        setResult(1,i);
                        finish();
                    }
                    else if(tenQuyen.equals("User")){
                        Intent i = new Intent();
                        i.putExtra("user",user);
                        i.putExtra("pass",pass);
                        i.putExtra("quyen",tenQuyen);
                        setResult(2,i);
                        finish();
                    }
                    else{
                        Intent i = new Intent();
                        i.putExtra("user",user);
                        i.putExtra("pass",pass);
                        i.putExtra("quyen",tenQuyen);
                        setResult(3,i);
                        finish();
                    }
                }
            }
        });

    }
}