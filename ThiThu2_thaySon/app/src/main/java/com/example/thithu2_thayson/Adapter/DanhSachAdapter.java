package com.example.thithu2_thayson.Adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thithu2_thayson.DAO.DanhSachDAO;
import com.example.thithu2_thayson.DTO.DanhSach;
import com.example.thithu2_thayson.R;

import java.util.ArrayList;

public class DanhSachAdapter extends RecyclerView.Adapter<DanhSachAdapter.DanhSachHolder> {

    Context context;
    ArrayList<DanhSach>  list;
    DanhSachDAO danhSachDAO;

    public DanhSachAdapter(Context context, ArrayList<DanhSach> list, DanhSachDAO danhSachDAO) {
        this.context = context;
        this.list = list;
        this.danhSachDAO = danhSachDAO;
    }

    @NonNull
    @Override
    public DanhSachHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new DanhSachHolder(((Activity)context).getLayoutInflater().inflate(R.layout.layout_recycler,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull DanhSachHolder holder, int position) {
        DanhSach ds = list.get(position);
        holder.tvCaThi.setText(String.valueOf(ds.getCaThi()));
        holder.tvPhongThi.setText(ds.getPhongThi());
        holder.tvTenMon.setText(ds.getTenMon());
        holder.tvNgayThi.setText(ds.getNgayThi());

        danhSachDAO = new DanhSachDAO(context);

        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Canh Bao");
                builder.setIcon(R.drawable.ic_launcher_background);
                builder.setMessage("Ban co muon xoa danh sach nay khong ?");
                builder.setCancelable(false);

                builder.setPositiveButton("Co", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        boolean check = danhSachDAO.deleteRow(ds);
                        if(check){
                            Toast.makeText(context, "Xoa thanh cong", Toast.LENGTH_SHORT).show();
                            list.clear();
                            list.addAll(danhSachDAO.getList());
                            notifyDataSetChanged();
                        }
                        else {
                            Toast.makeText(context, "Xoa khong thanh cong !!!!!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                builder.setNegativeButton("Khong", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                AlertDialog alertDialog = builder.create();
                alertDialog.show();

            }
        });

        holder.btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DanhSach ds = list.get(position);
                DialogUpdateDanhSach(ds);
            }
        });
    }

    public void DialogUpdateDanhSach(DanhSach dsUpdate){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_updatedanhsach,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText edtNgayThi = v.findViewById(R.id.edtNgayThi);
        EditText edtCaThi = v.findViewById(R.id.edtCaThi);
        EditText edtPhongThi = v.findViewById(R.id.edtPhongThi);
        EditText edtTenMon = v.findViewById(R.id.edtTenMon);
        Button btnUpdate = v.findViewById(R.id.btnThem);

        //set len
        edtNgayThi.setText(dsUpdate.getNgayThi());
        edtCaThi.setText(String.valueOf(dsUpdate.getCaThi()));
        edtPhongThi.setText(dsUpdate.getPhongThi());
        edtTenMon.setText(dsUpdate.getTenMon());

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ngay = edtNgayThi.getText().toString();
                int caThi = Integer.parseInt(edtCaThi.getText().toString());
                String phongThi = edtPhongThi.getText().toString();
                String tenMon = edtTenMon.getText().toString();

                DanhSach ds = new DanhSach(dsUpdate.getId(),ngay,caThi,phongThi,tenMon);
                boolean check = danhSachDAO.updateRow(ds);
                if(check){
                    Toast.makeText(context, "Update thanh cong", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(danhSachDAO.getList());
                    notifyDataSetChanged();
                    dialog.dismiss();
                }
                else {
                    Toast.makeText(context, "Update khong thanh cong !!!", Toast.LENGTH_SHORT).show();
                }
            }
        });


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
