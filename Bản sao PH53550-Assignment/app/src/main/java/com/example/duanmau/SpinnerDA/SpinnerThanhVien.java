package com.example.duanmau.SpinnerDA;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.duanmau.DTO.ThanhVienDTO;
import com.example.duanmau.R;

import java.util.ArrayList;

public class SpinnerThanhVien extends ArrayAdapter<ThanhVienDTO> {
    private Context context;
    private ArrayList<ThanhVienDTO> listThanhVien;
    TextView txt_spiner_thanhvien;

    public SpinnerThanhVien(@NonNull Context context, ArrayList<ThanhVienDTO> listThanhVien) {
        super(context, 0, listThanhVien);
        this.context = context;
        this.listThanhVien = listThanhVien;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            v = inflater.inflate(R.layout.item_row_spinnerthanhvien, null);

        }
        final ThanhVienDTO item = listThanhVien.get(position);
        if (item != null) {
            txt_spiner_thanhvien = v.findViewById(R.id.txt_spiner_thanhvien);
            txt_spiner_thanhvien.setText(item.getTenThanhvien() + "");
        }
        return v;
    }


    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            v = inflater.inflate(R.layout.item_row_spinnerthanhvien, null);

        }
        final ThanhVienDTO item = listThanhVien.get(position);
        if (item != null) {
            txt_spiner_thanhvien = v.findViewById(R.id.txt_spiner_thanhvien);
            txt_spiner_thanhvien.setText(item.getTenThanhvien() + "");
        }
        return v;
    }
}
