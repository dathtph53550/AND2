package com.example.nes24_final.Adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.nes24_final.DTO.PhanQuyen;
import com.example.nes24_final.R;
import com.example.nes24_final.DTO.PhanQuyen;
import com.example.nes24_final.R;

import java.util.ArrayList;

public class PhanQuyenAdapter extends BaseAdapter {

    private final Context context;
    private final ArrayList<PhanQuyen> list;

    public PhanQuyenAdapter(Context context, ArrayList<PhanQuyen> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater infl = ((Activity)context).getLayoutInflater();
        convertView = infl.inflate(R.layout.item_spinner,null);
        //anh xa
        ImageView imgHinh = convertView.findViewById(R.id.imghinh);
        TextView tvQuyen = convertView.findViewById(R.id.tv_quyen);
        //set
        imgHinh.setImageResource(list.get(position).getHinh());
        tvQuyen.setText(list.get(position).getTenQuyen());

        return convertView;
    }
}
