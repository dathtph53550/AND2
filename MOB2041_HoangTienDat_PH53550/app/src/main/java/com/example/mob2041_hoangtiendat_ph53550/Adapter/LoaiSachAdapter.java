package com.example.mob2041_hoangtiendat_ph53550.Adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mob2041_hoangtiendat_ph53550.DAO.LoaiSachDAO;
import com.example.mob2041_hoangtiendat_ph53550.Models.LoaiSach;
import com.example.mob2041_hoangtiendat_ph53550.R;

import java.util.ArrayList;

public class LoaiSachAdapter extends RecyclerView.Adapter<LoaiSachAdapter.LoaiSachHolder> {

    Context context;
    ArrayList<LoaiSach> list;
    LoaiSachDAO loaiSachDAO;

    public LoaiSachAdapter(Context context, ArrayList<LoaiSach> list, LoaiSachDAO loaiSachDAO) {
        this.context = context;
        this.list = list;
        this.loaiSachDAO = loaiSachDAO;
    }


    @NonNull
    @Override
    public LoaiSachHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.recycler_loaisach,parent,false);
        return new LoaiSachHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull LoaiSachHolder holder, int position) {
        LoaiSach ls = list.get(position);
        holder.tvMaLoai.setText("ID :" + ls.getMaLoai());
        holder.tvTenLoai.setText(ls.getTenLoai());

        holder.ivUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DialogUpdateLoaiSach(list.get(holder.getAdapterPosition()));
            }
        });


        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Thong Bao");
                builder.setMessage("Ban co chac chac xoa the loai nay khong ?");
                builder.setPositiveButton("Co", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int check = loaiSachDAO.xoaLoaiSach(list.get(holder.getAdapterPosition()).getMaLoai());
                        switch (check){
                            case -1:
                                Toast.makeText(context, "Xoa that bai", Toast.LENGTH_SHORT).show();
                                break;
                            case 0:
                                Toast.makeText(context, "Bạn cần xoá các cuốn sách trong thể loại này trước", Toast.LENGTH_SHORT).show();
                                break;
                            case 1:
                                Toast.makeText(context, "Xoa thanh cong !!", Toast.LENGTH_SHORT).show();
                                list.clear();
                                list.addAll(loaiSachDAO.getDSachLoaiSach());
                                notifyDataSetChanged();
                                break;
                        }
                    }
                });

                builder.setNegativeButton("Khong", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                AlertDialog dialog = builder.create();
                dialog.show();


            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void DialogUpdateLoaiSach(LoaiSach ls){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View v = ((Activity)context).getLayoutInflater().inflate(R.layout.dialog_loaisach_update,null);
        builder.setView(v);
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
        alertDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        EditText edtTenLoai = v.findViewById(R.id.edtTenLoai);
        Button btnUpdate = v.findViewById(R.id.btnThem);

        edtTenLoai.setText(ls.getTenLoai());

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tenLoai = edtTenLoai.getText().toString();
                LoaiSach loaiSachUpdate = new LoaiSach(ls.getMaLoai(),tenLoai);
                boolean check = loaiSachDAO.suaLoaiSach(loaiSachUpdate);

                if(check){
                    Toast.makeText(context, "Update thanh cong !!", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(loaiSachDAO.getDSachLoaiSach());
                    notifyDataSetChanged();
                    alertDialog.dismiss();
                }
                else {
                    Toast.makeText(context, "Update khong thanh cong !!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }



    class LoaiSachHolder extends RecyclerView.ViewHolder {
        TextView tvMaLoai,tvTenLoai;
        ImageView ivUpdate,ivDelete;
        public LoaiSachHolder(@NonNull View itemView) {
            super(itemView);
            tvMaLoai = itemView.findViewById(R.id.tvMaLoai);
            tvTenLoai = itemView.findViewById(R.id.tvTenLoai);
            ivUpdate = itemView.findViewById(R.id.ivUpdate);
            ivDelete = itemView.findViewById(R.id.ivDelete);
        }
    }
}
