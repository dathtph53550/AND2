package com.example.duanmau.SpinnerDA;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.duanmau.DTO.SachDTO;
import com.example.duanmau.R;

import java.util.ArrayList;

public class SpinnerSach extends ArrayAdapter<SachDTO> {
    private Context context;
    private ArrayList<SachDTO> listSach;
    TextView txt_spiner_sach;
    public SpinnerSach(@NonNull Context context, ArrayList<SachDTO> listSach) {
        super(context, 0,listSach);
        this.context = context;
        this.listSach = listSach;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            v = inflater.inflate(R.layout.item_row_spinnersach, null);

        }
        final SachDTO item = listSach.get(position);
        if (item != null) {
            txt_spiner_sach = v.findViewById(R.id.txt_spiner_sach);
            txt_spiner_sach.setText( item.getTenSach()+"");
        }
        return v;

    }

    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            v = inflater.inflate(R.layout.item_row_spinnersach, null);

        }
        final SachDTO item = listSach.get(position);
        if (item != null) {
            txt_spiner_sach = v.findViewById(R.id.txt_spiner_sach);
            txt_spiner_sach.setText( item.getTenSach()+"");
        }
        return v;
    }
}
