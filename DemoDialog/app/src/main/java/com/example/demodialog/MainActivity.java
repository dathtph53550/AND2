package com.example.demodialog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

//        ShowMsg("Thông Báo","Hôm nay học Android ......",this);
        showLoginDialog();


    }

    void ShowMsg (String title,String content, Context context){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        //thiet lap
        builder.setTitle(title);
        builder.setMessage(content);
        builder.setCancelable(false);
        builder.setIcon(android.R.drawable.ic_menu_help);
        //thiet lap nut bam

        builder.setPositiveButton("Bo Qua", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                finish();
            }
        });

        builder.create().show();
    }

    void showLoginDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(false);
        LayoutInflater inflater = getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_dialog_login,null);
        builder.setView(v);
        //Tao Dialog
        AlertDialog dialog = builder.create();
        //Viet code tuong tac voi cac view


        //hien thi
        dialog.show();
        //anh xa
        EditText edtUser = v.findViewById(R.id.edtUsername);
        EditText edtPass = v.findViewById(R.id.edtPassword);
        Button btnLogin = v.findViewById(R.id.btnDangNhap);
        Button btnBoQua = v.findViewById(R.id.btnBoQua);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //lay noi dung nguoi dung nhap
                String u = edtUser.getText().toString();
                String pass = edtPass.getText().toString();
                //neu co tuong tac voi CSDL thi viet code goi ham DAO o day
                if(u.equals("admin") && pass.equals("123")){
                    Toast.makeText(MainActivity.this, "Thanh cong", Toast.LENGTH_SHORT).show();
                    ShowMsg("Dang Nhap","Ban da dang nhap thanh cong",MainActivity.this);
                    dialog.dismiss();// tat dialog
                }
                else
                    Toast.makeText(MainActivity.this, "Yeu Cau Nhap lai", Toast.LENGTH_SHORT).show();
            }
        });

        btnBoQua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }
}