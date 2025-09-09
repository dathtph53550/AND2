package com.example.thithu5.Adapter;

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

import com.example.thithu5.DAO.DatBanDAO;
import com.example.thithu5.DTO.DatBan;
import com.example.thithu5.NotifyConfig;
import com.example.thithu5.R;

import java.util.ArrayList;
import java.util.Date;

public class DatBanAdapter  extends RecyclerView.Adapter<DatBanAdapter.DatBanHolder> {

    Context context;
    ArrayList<DatBan> list;
    DatBanDAO datBanDAO;

    public DatBanAdapter(Context context, ArrayList<DatBan> list, DatBanDAO datBanDAO) {
        this.context = context;
        this.list = list;
        this.datBanDAO = datBanDAO;
    }

    @NonNull
    @Override
    public DatBanHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new DatBanHolder(((Activity)context).getLayoutInflater().inflate(R.layout.recycler_datban,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull DatBanHolder holder, int position) {
        datBanDAO = new DatBanDAO(context);
        DatBan datBan = list.get(position);
        holder.tvID.setText("ID : " + datBan.getId());
        holder.tvSoBan.setText("SoBan : " + datBan.getSoBan());
        holder.tvThoiGian.setText("ThoiGian : " + datBan.getThoiGian());
        holder.tvGhiChu.setText("GhiChu : " + datBan.getGhiChu());

        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setIcon(R.drawable.ic_launcher_foreground);
                builder.setTitle("Xoa");
                builder.setMessage("Ban muon xoa no chu ??");
                builder.setCancelable(true);

                builder.setPositiveButton("Co", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        boolean check = datBanDAO.deleteRow(datBan);
                        if(check){
                            Toast.makeText(context, "Xoa thanh cong !!", Toast.LENGTH_SHORT).show();
                            list.clear();
                            list.addAll(datBanDAO.getList());
                            notifyDataSetChanged();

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

        holder.btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DialogUpdateDatBan(datBan);
            }
        });
    }



    public void DialogUpdateDatBan(DatBan datBanUpdate){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View v = ((Activity)context).getLayoutInflater().inflate(R.layout.dialog_update,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();


        //anh xa
        EditText edtSoBan =v.findViewById(R.id.edtSoBan);
        EditText edtThoiGian =v.findViewById(R.id.edtThoiGian);
        EditText edtGhiChu =v.findViewById(R.id.edtGhiChu);
        Button btnUpdate = v.findViewById(R.id.btnUpdate);

        //set len
        edtSoBan.setText(String.valueOf(datBanUpdate.getSoBan()));
        edtThoiGian.setText(datBanUpdate.getThoiGian());
        edtGhiChu.setText(datBanUpdate.getGhiChu());

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String soBan = edtSoBan.getText().toString();
                String thoGian = edtThoiGian.getText().toString();
                String ghiChu = edtGhiChu.getText().toString();

                DatBan datBan = new DatBan(datBanUpdate.getId(),Integer.parseInt(soBan),thoGian,ghiChu);
                boolean check = datBanDAO.updateRow(datBan);
                if(check){
                    Toast.makeText(context, "Update thanh cong", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(datBanDAO.getList());
                    notifyDataSetChanged();
                    dialog.dismiss();
                }

                else {
                    Toast.makeText(context, "Update khong thanh cong !!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }




    @Override
    public int getItemCount() {
        return list.size();
    }

    class DatBanHolder extends RecyclerView.ViewHolder {
        TextView tvID, tvSoBan, tvThoiGian,tvGhiChu;
        Button btnUpdate,btnDelete;
        public DatBanHolder(@NonNull View itemView) {
            super(itemView);
            tvID = itemView.findViewById(R.id.tvID);
            tvSoBan = itemView.findViewById(R.id.tvSoBan);
            tvThoiGian = itemView.findViewById(R.id.tvThoiGian);
            tvGhiChu = itemView.findViewById(R.id.tvGhiChu);
            btnUpdate = itemView.findViewById(R.id.btnUpdate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
