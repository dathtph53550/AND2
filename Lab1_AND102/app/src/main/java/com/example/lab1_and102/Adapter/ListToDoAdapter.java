package com.example.lab1_and102.Adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab1_and102.DTO.ToDo;
import com.example.lab1_and102.R;

import java.util.ArrayList;

public class ListToDoAdapter extends RecyclerView.Adapter<ListToDoAdapter.ToDoHolder> {

    Context context;
    ArrayList<ToDo> list;

    public ListToDoAdapter(Context context, ArrayList<ToDo> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ToDoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_recy,parent,false);
        return new ToDoHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ToDoHolder holder, int position) {
        ToDo toDo = list.get(position);
        holder.tvTitle.setText(toDo.getTitle());
        holder.tvContent.setText(toDo.getContent());
        holder.tvDate.setText(toDo.getDate());

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ToDoHolder extends RecyclerView.ViewHolder{
        TextView tvTitle,tvContent,tvDate;
        public ToDoHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.txTitle);
            tvContent = itemView.findViewById(R.id.tvContent);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
