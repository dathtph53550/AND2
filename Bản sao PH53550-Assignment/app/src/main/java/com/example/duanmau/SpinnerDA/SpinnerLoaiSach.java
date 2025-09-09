package com.example.duanmau.SpinnerDA;

import android.content.Context;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.duanmau.DTO.LoaiSachDTO;
import com.example.duanmau.R;

import java.util.ArrayList;

public class SpinnerLoaiSach extends ArrayAdapter<LoaiSachDTO> {
    private Context context;
    private ArrayList<LoaiSachDTO> listSach;
    TextView txtMaLaoiSacch_sp, txt_tenloaisach_sp;

    public SpinnerLoaiSach(@NonNull Context context, ArrayList<LoaiSachDTO> listSach) {
        super(context, 0, listSach);
        this.context = context;
        this.listSach = listSach;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        View v = convertView;
        if (v == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            v = inflater.inflate(R.layout.item_row_spinner, null);

        }
        final LoaiSachDTO item = listSach.get(position);
        if (item != null) {
            txtMaLaoiSacch_sp = v.findViewById(R.id.txt_maloaisach_sp);
            txt_tenloaisach_sp = v.findViewById(R.id.txt_tenloaisach_sp);
            txtMaLaoiSacch_sp.setText(item.getMaLoaiSach() + "");
            txt_tenloaisach_sp.setText(item.getTenLoaiSach() + "");
        }
        return v;

    }

    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            v = inflater.inflate(R.layout.item_row_spinner, null);

        }
        final LoaiSachDTO item = listSach.get(position);
        if (item != null) {
            txtMaLaoiSacch_sp = v.findViewById(R.id.txt_maloaisach_sp);
            txt_tenloaisach_sp = v.findViewById(R.id.txt_tenloaisach_sp);
            txtMaLaoiSacch_sp.setText(item.getMaLoaiSach() + "");
            txt_tenloaisach_sp.setText(item.getTenLoaiSach() + "");
        }
        return v;

    }
}
