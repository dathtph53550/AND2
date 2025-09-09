package com.example.demosqlite_2.Adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.demosqlite_2.DTO.CatDTO;
import com.example.demosqlite_2.R;

import java.util.ArrayList;

public class DemoRecyclerViewAdapter
        extends RecyclerView.Adapter<DemoRecyclerViewAdapter.DemoViewHolder> {

    Context context;
    ArrayList<CatDTO> list;

    public DemoRecyclerViewAdapter(Context context, ArrayList<CatDTO> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public DemoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.row_list_cat,parent,false);
        return new DemoViewHolder(v) ;
    }

    @Override
    public void onBindViewHolder(@NonNull DemoViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }

    class DemoViewHolder extends RecyclerView.ViewHolder{
        TextView tvId,tvName;
        public DemoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tv_id);
        }
    }
}
