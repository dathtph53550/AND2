package com.example.demosqlite_2.Adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.demosqlite_2.DTO.CatDTO;
import com.example.demosqlite_2.R;

import java.util.ArrayList;

public class CatAdapter extends BaseAdapter {

    Context context;
    ArrayList<CatDTO> listCat;

    public CatAdapter(Context context, ArrayList<CatDTO> listCat) {
        this.context = context;
        this.listCat = listCat;
    }

    @Override
    public int getCount() {
        return listCat.size();
    }

    @Override
    public Object getItem(int position) {
        return listCat.get(position);
    }

    @Override
    public long getItemId(int position) {
        return listCat.get(position).getId();
    }

    @Override
    public View getView(int position, View v, ViewGroup parent) {
        View row;
        if(v != null)
            row = v;
        else {
            LayoutInflater inflater = ((Activity)context).getLayoutInflater();
            row = inflater.inflate(R.layout.row_list_cat,null);
        }
        // chú y dấu { }
        CatDTO objCat = listCat.get(position);
        TextView tvId = row.findViewById(R.id.tv_id);
        TextView tvName = row.findViewById(R.id.tv_name);
        tvId.setText(objCat.getId() +"");
        tvName.setText(objCat.getName());



        return row;
    }
}
