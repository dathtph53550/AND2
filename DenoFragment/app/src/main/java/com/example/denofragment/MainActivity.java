package com.example.denofragment;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity {
    Button btnXemFrag1,btnXemFrag2;
    FragmentManager fm;
    Frag01 frag01;
    Frag02 frag02;
    TextView tvTieuDe;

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
        //Anh xa
        btnXemFrag1 = findViewById(R.id.btn_xem_frag1);
        btnXemFrag2 = findViewById(R.id.btn_xem_frag2);
        tvTieuDe = findViewById(R.id.tvTieuDe);

        //khoi tao
        fm = getSupportFragmentManager();
        frag01 = new Frag01();
        frag02 = new Frag02();

        //gan mac dinh khi vao activity se hien thi frag01
        fm.beginTransaction().add(R.id.frag_container01,frag01,"f01")
                .commit();
        // chay thu
        //Viet code cho cac nut bam
        btnXemFrag1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fm.beginTransaction().replace(R.id.frag_container01,frag01).commit();
                // gỬI Dữ liệu sang frag01 bằng cách : Gắn tag hoặc tìm kiếm fragment theo ID
                // sau đó gọi hàm nhận dữ llieeuj
                // gắn tag
                fm.beginTransaction().replace(R.id.frag_container01,frag01,"f01").commit();
                Frag01 tmp =  ((Frag01) fm.findFragmentByTag("f01"));
                tmp.NhanDuLieuChuoi("Chuoi ABC12343");

            }
        });

        btnXemFrag2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fm.beginTransaction().replace(R.id.frag_container01,frag02).commit();
            }
        });

        //vi du gui du lieu vao Fragment 01
        Button btnSend = findViewById(R.id.btn_send_frag01);
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Frag01 tmp = (Frag01) fm.findFragmentByTag("f01");
                if(tmp != null){
                    tmp.NhanDuLieuChuoi("Chuasoiadnajsd");
                }
                else
                    Toast.makeText(MainActivity.this, "Khong tim duoc Frag 01", Toast.LENGTH_SHORT).show();
            }
        });
    }
    public void NhanChuoi(String chuoi){
        tvTieuDe.setText("Chuoi gui tu Fragment : " + chuoi);
    }

}