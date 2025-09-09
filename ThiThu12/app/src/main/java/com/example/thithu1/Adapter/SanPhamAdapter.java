package com.example.thithu1.Adapter;

import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class SanPhamAdapter extends RecyclerView.Adapter<SanPhamAdapter.SanPhamHolder> {


    @NonNull
    @Override
    public SanPhamHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull SanPhamHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }

    class SanPhamHolder extends RecyclerView.ViewHolder {
        public SanPhamHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
