package com.example.nes24_final.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nes24_final.Adapter.AdapterThongBao;
import com.example.nes24_final.DAO.TuVanDAO;
import com.example.nes24_final.DTO.TuVan;
import com.example.nes24_final.R;

import java.util.ArrayList;

public class ThongBaoTuVan extends AppCompatActivity {

    RecyclerView rycThongBao;
    Button btnXem;
    ArrayList<TuVan> list;
    TuVanDAO tuVanDAO;
    AdapterThongBao adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_thong_bao_tu_van);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rycThongBao = findViewById(R.id.rycThongBao);
        Button btnXem = findViewById(R.id.btnXem);
        tuVanDAO = new TuVanDAO(this);
        list = tuVanDAO.getListThongBao();
        adapter = new AdapterThongBao(this,list,tuVanDAO);

        rycThongBao.setAdapter(adapter);

        btnXem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ThongBaoTuVan.this, Login.class));
            }
        });

    }
}