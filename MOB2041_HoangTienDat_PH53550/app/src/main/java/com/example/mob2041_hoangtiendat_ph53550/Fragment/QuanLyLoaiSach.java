package com.example.mob2041_hoangtiendat_ph53550.Fragment;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob2041_hoangtiendat_ph53550.Adapter.LoaiSachAdapter;
import com.example.mob2041_hoangtiendat_ph53550.DAO.LoaiSachDAO;
import com.example.mob2041_hoangtiendat_ph53550.Models.LoaiSach;
import com.example.mob2041_hoangtiendat_ph53550.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

public class QuanLyLoaiSach extends Fragment {
    LoaiSachDAO loaiSachDAO;
    ArrayList<LoaiSach> list;
    LoaiSachAdapter adapter;
    RelativeLayout relativeLoaiSach;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_quanlyloaisach,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView rycLoaiSach = view.findViewById(R.id.rycLoaiSach);
        FloatingActionButton btnAdd = view.findViewById(R.id.floatadd);
        relativeLoaiSach = view.findViewById(R.id.relativeLoaiSach);

        loaiSachDAO = new LoaiSachDAO(getContext());
        list = loaiSachDAO.getDSachLoaiSach();
        adapter = new LoaiSachAdapter(getContext(),list,loaiSachDAO);
        rycLoaiSach.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoaiSach ls = new LoaiSach();
                DialogThemLoaiSach(ls);
            }
        });

    }

    public void DialogThemLoaiSach(LoaiSach ls){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View v = ((Activity)getContext()).getLayoutInflater().inflate(R.layout.dialog_loaisach_them,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.show();

        //anh xa
        EditText edtTenLoai = v.findViewById(R.id.edtTenLoai);
        Button btnThem = v.findViewById(R.id.btnThem);

        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ten = edtTenLoai.getText().toString();
                if (ten.trim().isEmpty()){
                    Toast.makeText(getContext(), "Vui long nhap day du thong tin !!", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean check = loaiSachDAO.themLoaiSach(ten);
                if(check){
//                    Toast.makeText(getContext(), "Them thanh cong !!", Toast.LENGTH_SHORT).show();
                    Snackbar.make(relativeLoaiSach,"Them thanh cong !!!",Snackbar.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(loaiSachDAO.getDSachLoaiSach());
                    adapter.notifyDataSetChanged();
                    dialog.dismiss();
                }
                else {
                    Toast.makeText(getContext(), "Them that bai !!", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
}
