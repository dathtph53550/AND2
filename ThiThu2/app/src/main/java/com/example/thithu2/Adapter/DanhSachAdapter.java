package com.example.thithu2.Adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thithu2.DAO.DanhSachDAO;
import com.example.thithu2.DTO.DanhSach;
import com.example.thithu2.R;

import java.util.ArrayList;

public class DanhSachAdapter extends RecyclerView.Adapter<DanhSachAdapter.DanhSachHolder> {

    Context context;
    ArrayList<DanhSach> list;
    DanhSachDAO danhSachDAO;

    public DanhSachAdapter(Context context, ArrayList<DanhSach> list, DanhSachDAO danhSachDAO) {
        this.context = context;
        this.list = list;
        this.danhSachDAO = danhSachDAO;
    }

    @NonNull
    @Override
    public DanhSachHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_recycler,parent,false);
        return new DanhSachHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull DanhSachHolder holder, int position) {
        DanhSach ds = list.get(position);
        holder.tvCaThi.setText(String.valueOf(ds.getCaThi()));
        holder.tvNgayThi.setText(ds.getNgayThi());
        holder.tvPhongThi.setText(ds.getPhongThi());
        holder.tvTenMon.setText(ds.getTenMon());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class DanhSachHolder extends RecyclerView.ViewHolder {

        TextView tvCaThi,tvPhongThi,tvTenMon,tvNgayThi;
        Button btnDelete,btnUpdate;
        public DanhSachHolder(@NonNull View itemView) {
            super(itemView);
            tvCaThi = itemView.findViewById(R.id.tvCaThi);
            tvPhongThi = itemView.findViewById(R.id.tvPhongThi);
            tvTenMon = itemView.findViewById(R.id.tvTenMon);
            tvNgayThi = itemView.findViewById(R.id.tvNgayThi);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnUpdate = itemView.findViewById(R.id.btnUpdate);
        }
    }
}
