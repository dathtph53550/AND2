package com.example.lab1_final.Adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.lab1_final.DTO.ToDo;
import com.example.lab1_final.R;

import java.util.ArrayList;

public class ToDoAdapter extends BaseAdapter {

    Context context;
    ArrayList<ToDo> list;

    public ToDoAdapter(Context context, ArrayList<ToDo> list) {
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
    public View getView(int position, View v, ViewGroup parent) {
        View row;
        if(v != null)
            row = v;
        else {
            LayoutInflater inflater = ((Activity)context).getLayoutInflater();
            row = inflater.inflate(R.layout.layout_recy,null);
        }
        // chú y dấu { }
        ToDo toDo = list.get(position);
        //anh xa
        TextView tvTitle = row.findViewById(R.id.tvTitle);
        TextView tvContent = row.findViewById(R.id.tvContent);
        TextView tvDate = row.findViewById(R.id.tvDate);
        //set
        tvTitle.setText(toDo.getTitle());
        tvContent.setText(toDo.getContent());
        tvDate.setText(toDo.getDate());



        return row;
    }
}
