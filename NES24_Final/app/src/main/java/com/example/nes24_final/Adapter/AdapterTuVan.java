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

public class AdapterTuVan extends RecyclerView.Adapter<AdapterTuVan.TuVanHolder> {
    Context context;
    ArrayList<TuVan> list;
    public final TuVanDAO tuVanDAO;

    public AdapterTuVan(Context context, ArrayList<TuVan> list, TuVanDAO tuVanDAO) {
        this.context = context;
        this.list = list;
        this.tuVanDAO = tuVanDAO;
    }

    @NonNull
    @Override
    public TuVanHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_recycler_tuvan,parent,false);
        return new TuVanHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TuVanHolder holder, int position) {
        TuVan tuVan = list.get(position);
        holder.tvUserTuVan.setText(tuVan.getUser());
        holder.tvNgayGuiTuVan.setText(tuVan.getNgayGui());
        holder.tvNoiDungTuVan.setText(tuVan.getNoiDung());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class TuVanHolder extends RecyclerView.ViewHolder {
        TextView tvUserTuVan,tvNgayGuiTuVan,tvNoiDungTuVan;

        public TuVanHolder(@NonNull View itemView) {
            super(itemView);
            tvUserTuVan = itemView.findViewById(R.id.tvUserTuVan);
            tvNgayGuiTuVan = itemView.findViewById(R.id.tvNgayGuiTuVan);
            tvNoiDungTuVan = itemView.findViewById(R.id.tvNoiDungTuVan);
        }
    }
}
