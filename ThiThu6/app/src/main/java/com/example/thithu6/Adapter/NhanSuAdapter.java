package com.example.thithu6.Adapter;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thithu6.DAO.DanhSachDAO;
import com.example.thithu6.DTO.NhanSu;
import com.example.thithu6.NotifyConfig;
import com.example.thithu6.R;

import java.util.ArrayList;
import java.util.Date;

public class NhanSuAdapter extends RecyclerView.Adapter<NhanSuAdapter.NhanSuHolder> {

    Context context;
    ArrayList<NhanSu> list;
    DanhSachDAO danhSachDAO;

    public NhanSuAdapter(Context context, ArrayList<NhanSu> list, DanhSachDAO danhSachDAO) {
        this.context = context;
        this.list = list;
        this.danhSachDAO = danhSachDAO;
    }

    @NonNull
    @Override
    public NhanSuHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new NhanSuHolder(((Activity)context).getLayoutInflater().inflate(R.layout.recycler_danhsach,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull NhanSuHolder holder, int position) {
        danhSachDAO = new DanhSachDAO(context);
        NhanSu nhanSu = list.get(position);
        holder.tvMa.setText(nhanSu.getManv());
        holder.tvTen.setText(nhanSu.getHoTen());
        holder.tvTuoi.setText(String.valueOf(nhanSu.getTuoi()));

        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setIcon(R.drawable.ic_launcher_background);
                builder.setMessage("Bạn có muốn xoá không ?");
                builder.setTitle("Xoá");

                builder.setPositiveButton("Có", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        boolean check = danhSachDAO.deleteRow(nhanSu);
                        if(check){
                            Toast.makeText(context, "Xoá thành công !!", Toast.LENGTH_SHORT).show();
                            list.clear();
                            list.addAll(danhSachDAO.getList());
                            notifyDataSetChanged();
                            guiThongBao(nhanSu);
                            dialog.dismiss();
                        }
                    }
                });

                builder.setNegativeButton("Không", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });

        holder.btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DialogUpdateNhanSu(nhanSu);
            }
        });
    }

    public void DialogUpdateNhanSu(NhanSu nhanSuUpdate){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View v = ((Activity)context).getLayoutInflater().inflate(R.layout.dialog_update_danhsach,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText edtMa = v.findViewById(R.id.edtMa);
        EditText edtTen = v.findViewById(R.id.edtTen);
        EditText edtTuoi = v.findViewById(R.id.edtTuoi);
        Button btnUpdate = v.findViewById(R.id.btnUpdate);

        //set len
        edtMa.setText(nhanSuUpdate.getManv());
        edtTen.setText(nhanSuUpdate.getHoTen());
        edtTuoi.setText(String.valueOf(nhanSuUpdate.getTuoi()));

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ma = edtMa.getText().toString();
                String ten = edtTen.getText().toString();
                String tuoi = edtTuoi.getText().toString();

                NhanSu ns = new NhanSu(ma,ten,Integer.parseInt(tuoi));
                boolean check = danhSachDAO.updateRow(ns);
                if (check){
                    Toast.makeText(context, "Update thanh cong", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(danhSachDAO.getList());
                    notifyDataSetChanged();
                    dialog.dismiss();
                }
                else {
                    Toast.makeText(context, "Update khong thanh cong !!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void guiThongBao(NhanSu nhanSu){
        Notification notification = new Notification.Builder(
                context, NotifyConfig.CHANEL_ID
        )
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentText("Xoa thanh cong Ma NV : " + nhanSu.getManv())
                .setContentTitle("Xoa")
                .build();

        NotificationManagerCompat notificationManagerCompat = NotificationManagerCompat.from(context);

        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
        != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions((Activity) context,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS},999);
        }
        else {
            int id_noty = (int) new Date().getTime();
            notificationManagerCompat.notify(id_noty,notification);
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class NhanSuHolder extends RecyclerView.ViewHolder {
        TextView tvMa,tvTen,tvTuoi;
        Button btnUpdate,btnDelete;
        public NhanSuHolder(@NonNull View itemView) {
            super(itemView);

            tvMa = itemView.findViewById(R.id.tvMa);
            tvTen = itemView.findViewById(R.id.tvTen);
            tvTuoi = itemView.findViewById(R.id.tvTuoi);
            btnUpdate = itemView.findViewById(R.id.btnUpdate);
            btnDelete = itemView.findViewById(R.id.btnXoa);
        }
    }
}
