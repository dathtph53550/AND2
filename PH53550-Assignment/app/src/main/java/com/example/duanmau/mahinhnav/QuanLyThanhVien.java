package com.example.duanmau.mahinhnav;


import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.duanmau.Adapter.ThanhVienAdapter;
import com.example.duanmau.DAO.ThanhVienDAO;
import com.example.duanmau.DTO.ThanhVienDTO;
import com.example.duanmau.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class QuanLyThanhVien extends Fragment {
    private FloatingActionButton btn_add_tv;
    ListView lv_thanhvien;
    ThanhVienAdapter thanhVienAdapter;
    ArrayList<ThanhVienDTO> listThanhVien;
    ThanhVienDAO thanhVienDAO;
    ThanhVienDTO thanhVienDTO;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.quanlythanhvien, container, false);
        btn_add_tv = v.findViewById(R.id.btn_add_thanhvien);
        lv_thanhvien = v.findViewById(R.id.lv_thanhvien);

        thanhVienDAO = new ThanhVienDAO(getActivity());
        capnhatlv();
        return v;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        btn_add_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                View view1 = LayoutInflater.from(getContext()).inflate(R.layout.dialog_thanhvien, null);
                builder.setView(view1);
                AlertDialog alertDialog = builder.create();
                alertDialog.show();
                thanhVienDTO = new ThanhVienDTO();
                EditText edt_matv = view1.findViewById(R.id.edt_mathanhvien);
                EditText edt_tentv = view1.findViewById(R.id.edt_tenthanhvien);
                EditText edt_namsinh = view1.findViewById(R.id.edt_namsinhthanhvien);
                Button btn_huy = view1.findViewById(R.id.btn_huy);
                Button btn_luu = view1.findViewById(R.id.btn_luu);

                btn_luu.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        String matv = edt_matv.getText().toString();
                        String tentv = edt_tentv.getText().toString();
                        String namsinh = edt_namsinh.getText().toString();

                        thanhVienDTO.setMaThanhVien(Integer.parseInt(matv + ""));
                        thanhVienDTO.setTenThanhvien(tentv);
                        thanhVienDTO.setNamSinh(Integer.parseInt(namsinh + ""));
                        thanhVienDAO.AddRowThanhVien(thanhVienDTO);
                        capnhatlv();
                        alertDialog.dismiss();
                    }
                });


            }
        });



    }

    void capnhatlv() {
        listThanhVien = (ArrayList<ThanhVienDTO>) thanhVienDAO.getAll();
        thanhVienAdapter = new ThanhVienAdapter(getActivity(), listThanhVien);
        lv_thanhvien.setAdapter(thanhVienAdapter);
    }
}
