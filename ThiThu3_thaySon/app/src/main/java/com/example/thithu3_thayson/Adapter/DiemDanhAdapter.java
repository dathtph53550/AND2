package com.example.thithu3_thayson.Adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thithu3_thayson.DAO.DiemDanhDAO;
import com.example.thithu3_thayson.DTO.DiemDanh;
import com.example.thithu3_thayson.R;

import java.util.ArrayList;

public class DiemDanhAdapter extends RecyclerView.Adapter<DiemDanhAdapter.DiemDanhHolder> {

    Context context;
    ArrayList<DiemDanh> list;
    DiemDanhDAO diemDanhDAO;

    public DiemDanhAdapter(Context context, ArrayList<DiemDanh> list, DiemDanhDAO diemDanhDAO) {
        this.context = context;
        this.list = list;
        this.diemDanhDAO = diemDanhDAO;
    }

    @NonNull
    @Override
    public DiemDanhHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new DiemDanhHolder(((Activity)context).getLayoutInflater().inflate(R.layout.recycler_danhsach,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull DiemDanhHolder holder, int position) {
        diemDanhDAO = new DiemDanhDAO(context);
        DiemDanh dd = list.get(position);
        holder.tvMaSV.setText("Mã :" + dd.getMa());
        holder.tvTenSV.setText("Tên : "+ dd.getHoTen());
        holder.tvBuoiVang.setText("Buổi Vắng : "+dd.getTong_Vang());


        holder.btnXoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Cảnh Báo");
                builder.setMessage("Bạn có chắc chắn muốn xoá công việc này không ?");
                builder.setCancelable(false);

                builder.setPositiveButton("Có", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        boolean check = diemDanhDAO.deleteRow(dd);
                        if(check){
                            Toast.makeText(context, "Xoa Thanh cong", Toast.LENGTH_SHORT).show();
//                            list.clear();
//                            list = toDoDao.getList();
//                            notifyDataSetChanged();

                            list.remove(holder.getAdapterPosition());
                            notifyItemRemoved(holder.getAdapterPosition());
                        }
                        else{
                            Toast.makeText(context, "Xoa That Bai", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
                builder.setNegativeButton("Không", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });



                AlertDialog alertDialog = builder.create();
                alertDialog.show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class DiemDanhHolder extends RecyclerView.ViewHolder {
        TextView tvMaSV,tvTenSV,tvBuoiVang;
        Button btnXoa;
        public DiemDanhHolder(@NonNull View itemView) {
            super(itemView);
            tvMaSV = itemView.findViewById(R.id.tvMaSV);
            tvTenSV = itemView.findViewById(R.id.tvTenSV);
            tvBuoiVang = itemView.findViewById(R.id.tvBuoiVang);
            btnXoa = itemView.findViewById(R.id.btnXoa);
        }
    }
}
