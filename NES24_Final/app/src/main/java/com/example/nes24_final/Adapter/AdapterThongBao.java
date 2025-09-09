package com.example.nes24_final.Adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nes24_final.DAO.TuVanDAO;
import com.example.nes24_final.DTO.TuVan;
import com.example.nes24_final.R;

import java.util.ArrayList;

public class AdapterThongBao extends RecyclerView.Adapter<AdapterThongBao.ThongBaoHolder> {

    Context context;
    ArrayList<TuVan> list;
    public final TuVanDAO tuVanDAO;

    public AdapterThongBao(Context context, ArrayList<TuVan> list, TuVanDAO tuVanDAO) {
        this.context = context;
        this.list = list;
        this.tuVanDAO = tuVanDAO;
    }

    @NonNull
    @Override
    public ThongBaoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_recycler_tuvan2,parent,false);
        return new ThongBaoHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ThongBaoHolder holder, int position) {
        TuVan tuVan = list.get(position);
        holder.tvUserTuVan.setText(tuVan.getUser());
        holder.tvNgayGuiTuVan.setText(tuVan.getNgayGui());
        holder.tvNoiDungTuVan.setText(tuVan.getNoiDung());
        holder.tvIdChuyenGia.setText(String.valueOf(tuVan.getIdChuyenGia()));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ThongBaoHolder extends RecyclerView.ViewHolder {
        TextView tvUserTuVan,tvNgayGuiTuVan,tvNoiDungTuVan,tvIdChuyenGia;
        public ThongBaoHolder(@NonNull View itemView) {
            super(itemView);
            tvUserTuVan = itemView.findViewById(R.id.tvUserTuVan);
            tvNgayGuiTuVan = itemView.findViewById(R.id.tvNgayGuiTuVan);
            tvNoiDungTuVan = itemView.findViewById(R.id.tvNoiDungTuVan);
            tvIdChuyenGia = itemView.findViewById(R.id.tvIdChuyenGia);
        }
    }
}
