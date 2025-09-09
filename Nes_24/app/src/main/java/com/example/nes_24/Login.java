package com.example.nes_24;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.nes_24.Adapter.PhanQuyenAdapter;
import com.example.nes_24.Model.PhanQuyen;

import java.util.ArrayList;

public class Login extends AppCompatActivity {

    PhanQuyenAdapter adapter;
    Spinner spnQuyen;
    ArrayList<PhanQuyen> listQuyen;
    String userRegister,passRegister,quyenRegister,tenQuyenLogin;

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
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);
        //bntResiter
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this,Register.class);
                myLaucher.launch(intent);
            }
        });

        //kiem tra thong tin dang nhap
        SharedPreferences preferences = getSharedPreferences("INFO",MODE_PRIVATE);
        boolean isRemember = preferences.getBoolean("isRemember", false);
        if (isRemember){
            edtUser.setText(preferences.getString("userLogin",""));
            edtPass.setText(preferences.getString("passLogin",""));
            String quyenLuu = preferences.getString("quyenLogin","");
            if(quyenLuu.equals("Admin")){
                spnQuyen.setSelection(0);
            }
            else if(quyenLuu.equals("User")){
                spnQuyen.setSelection(1);
            }
            else {
                spnQuyen.setSelection(2);
            }
            chkRemember.setChecked(isRemember);

            userRegister = preferences.getString("userLogin","");
            passRegister = preferences.getString("passLogin","");
        }
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userLogin = edtUser.getText().toString();
                String passLogin = edtPass.getText().toString();

                if(userLogin.length() > 0 && passLogin.length() > 0 && userLogin.equals(userRegister) && passLogin.equals(passRegister)){
                    //checkRemmmberMe
                    if(chkRemember.isChecked()){
                        SharedPreferences preferences = getSharedPreferences("INFO",MODE_PRIVATE);
                        SharedPreferences.Editor editor = preferences.edit();
                        editor.putString("userLogin",userLogin);
                        editor.putString("passLogin",passLogin);
                        editor.putString("quyenLogin",tenQuyenLogin);
                        editor.putBoolean("isRemember",chkRemember.isChecked());
                        editor.apply();
                    }else{
                        SharedPreferences preference1 = getSharedPreferences("INFO",MODE_PRIVATE);
                        SharedPreferences.Editor editor = preference1.edit();
                        editor.clear();
                        editor.apply();
                    }
                    //khac
                    if(quyenRegister.equals(tenQuyenLogin) && quyenRegister.equals("Admin")){
                        startActivity(new Intent(Login.this,Admin.class));
                        Toast.makeText(Login.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                    }
                    else if(quyenRegister.equals(tenQuyenLogin) && quyenRegister.equals("User")){
                        startActivity(new Intent(Login.this,User.class));
                        Toast.makeText(Login.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                    }
                    else if(quyenRegister.equals(tenQuyenLogin) && quyenRegister.equals("Chuyên Gia")){
                        startActivity(new Intent(Login.this,ChuyenGia.class));
                        Toast.makeText(Login.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                    }
                    else{
                        Toast.makeText(Login.this, "Tài khoản của bạn không phù hợp với Quyền !!", Toast.LENGTH_SHORT).show();
                    }
                }
                else {
                    Toast.makeText(Login.this, "User hoặc Pass sai vui lòng nhập lại !!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        //spn
        spnQuyen.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                tenQuyenLogin = listQuyen.get(position).getTenQuyen();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    //lang nghe
    private ActivityResultLauncher<Intent> myLaucher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    new ActivityResultCallback<ActivityResult>() {
                        @Override
                        public void onActivityResult(ActivityResult o) {
                            //noi xu ly du lieu tra ve tu Register
                            if (o.getResultCode() == 1){
                                Intent i = o.getData();
                                userRegister = i.getStringExtra("user");
                                passRegister = i.getStringExtra("pass");
                                quyenRegister = i.getStringExtra("quyen");
                                Toast.makeText(Login.this, userRegister + " " + passRegister + " " + quyenRegister, Toast.LENGTH_SHORT).show();
                            }
                            else if (o.getResultCode() == 2){
                                Intent i = o.getData();
                                userRegister = i.getStringExtra("user");
                                passRegister = i.getStringExtra("pass");
                                quyenRegister = i.getStringExtra("quyen");
                                Toast.makeText(Login.this, userRegister + " " + passRegister + " " + quyenRegister, Toast.LENGTH_SHORT).show();
                            }
                            else if(o.getResultCode() == 3){
                                Intent i = o.getData();
                                userRegister = i.getStringExtra("user");
                                passRegister = i.getStringExtra("pass");
                                quyenRegister = i.getStringExtra("quyen");
                                Toast.makeText(Login.this, userRegister + " " + passRegister + " " + quyenRegister, Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
}