package com.example.duanmau.Adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.duanmau.DAO.SachDAO;
import com.example.duanmau.DTO.Sach;
import com.example.duanmau.R;

import java.util.ArrayList;

public class SachAdapter extends RecyclerView.Adapter<SachAdapter.SachHolder> {

    Context context;
    ArrayList<Sach> list;
    SachDAO sachDAO;

    public SachAdapter(Context context, ArrayList<Sach> list, SachDAO sachDAO) {
        this.context = context;
        this.list = list;
        this.sachDAO = sachDAO;
    }

    @NonNull
    @Override
    public SachHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new SachHolder(((Activity)context).getLayoutInflater().inflate(R.layout.recycler_sach,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull SachHolder holder, int position) {
        Sach s = list.get(position);
        holder.tvMaLoai.setText("ID :" + String.valueOf(s.getMaLoai()));
        holder.tvTen.setText(s.getTenSach());
        holder.tvTacGia.setText(s.getTacGia());
        holder.tvGia.setText(String.valueOf(s.getGiaBan()));
        holder.tvTenLoai.setText(s.getTenLoai());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class SachHolder extends RecyclerView.ViewHolder {

        TextView tvMaLoai,tvTen,tvTacGia,tvGia,tvTenLoai;
        ImageView btnUpdate,btnDelete;
        public SachHolder(@NonNull View itemView) {
            super(itemView);
            tvMaLoai = itemView.findViewById(R.id.tvMaLoai);
            tvTen = itemView.findViewById(R.id.tvTen);
            tvTacGia = itemView.findViewById(R.id.tvTacGia);
            tvGia = itemView.findViewById(R.id.tvGia);
            tvTenLoai = itemView.findViewById(R.id.tvTenLoai);
            btnDelete = itemView.findViewById(R.id.ivDelete);
            btnUpdate = itemView.findViewById(R.id.ivUpdate);
        }
    }
}
