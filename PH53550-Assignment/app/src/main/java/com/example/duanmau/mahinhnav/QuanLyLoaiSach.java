package com.example.duanmau.mahinhnav;


import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.duanmau.Adapter.LoaiSachAdapter;
import com.example.duanmau.Adapter.ThanhVienAdapter;
import com.example.duanmau.DAO.LoaiSachDAO;
import com.example.duanmau.DAO.ThanhVienDAO;
import com.example.duanmau.DTO.LoaiSachDTO;
import com.example.duanmau.DTO.ThanhVienDTO;
import com.example.duanmau.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class QuanLyLoaiSach extends Fragment {
    FloatingActionButton btn_add_Loaisach;
    ListView lv_loaisach;
    LoaiSachAdapter loaiSachAdapter;
    ArrayList<LoaiSachDTO> listLoaisach;
    LoaiSachDTO loaiSachDTO;
    LoaiSachDAO loaiSachDAO;





    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
       View v = inflater.inflate(R.layout.quanlyloaisach,container,false);
       btn_add_Loaisach = v.findViewById(R.id.btn_add_loaisach);
       lv_loaisach = v.findViewById(R.id.lv_loaisach);
       loaiSachDAO = new LoaiSachDAO(getActivity());
       capnhatlv();
       return v;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        btn_add_Loaisach.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                View view1 = LayoutInflater.from(getContext()).inflate(R.layout.dialog_loaisach, null);
                builder.setView(view1);
                AlertDialog alertDialog = builder.create();
                alertDialog.show();
                loaiSachDTO = new LoaiSachDTO();
                EditText edt_maloaisach = view1.findViewById(R.id.edt_maloaisach);
                EditText edt_tenloaisach = view1.findViewById(R.id.edt_tenloaisach);
                Button btn_huy_loaisach = view1.findViewById(R.id.btn_huy_loaisach);
                Button btn_luu_loaisach = view1.findViewById(R.id.btn_luu_loaisach);

                btn_luu_loaisach.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        String maloaisach = edt_maloaisach.getText().toString();
                        String tenloaisach = edt_tenloaisach.getText().toString();
                        loaiSachDTO.setMaLoaiSach(Integer.parseInt(maloaisach + ""));
                        loaiSachDTO.setTenLoaiSach(tenloaisach);
                        loaiSachDAO.AddRowLoaiSach(loaiSachDTO);
                        capnhatlv();
                        alertDialog.dismiss();

                    }

                });
            }
        });
    }

    private void capnhatlv() {
        listLoaisach = (ArrayList<LoaiSachDTO>) loaiSachDAO.getAllLoaiSach();
        loaiSachAdapter = new LoaiSachAdapter(getActivity(), listLoaisach);
        lv_loaisach.setAdapter(loaiSachAdapter);

    }
}
