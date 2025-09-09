package com.example.thithu1.Adapter;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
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

import com.example.thithu1.DAO.DanhSachDAO;
import com.example.thithu1.DTO.DanhSach;
import com.example.thithu1.MainActivity;
import com.example.thithu1.NotifyConfig;
import com.example.thithu1.R;

import java.util.ArrayList;
import java.util.Date;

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
        holder.tvNgayThi.setText( ds.getNgayThi());
        holder.tvPhongThi.setText(ds.getPhongThi());
        holder.tvTenMon.setText(ds.getTenMon());
        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Cảnh Báo");
                builder.setIcon(R.drawable.warningg);
                builder.setMessage("Bạn có chắc chắn muốn xoá công việc này không ?");
                builder.setCancelable(false);

                builder.setPositiveButton("Có", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        boolean check = danhSachDAO.deleteRow(ds);
                        if(check){
                            Toast.makeText(context, "Xoa Thanh cong", Toast.LENGTH_SHORT).show();
//                            list.clear();
//                            list = toDoDao.getList();
//                            notifyDataSetChanged();

                            list.remove(holder.getAdapterPosition());
                            notifyItemRemoved(holder.getAdapterPosition());
                            GuiThongBao(ds);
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

        holder.btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DanhSach ds = list.get(position);
                DialogUpdateDanhSach(ds);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public void DialogUpdateDanhSach(DanhSach dsUpdate){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialogudaptedanhsach,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText tvNgayThi = v.findViewById(R.id.edtNgayThi);
        EditText tvCaThi = v.findViewById(R.id.edtCaThi);
        EditText tvPhongThi = v.findViewById(R.id.edtPhongThi);
        EditText tvTenMon = v.findViewById(R.id.edtTenMon);
        Button btnUpdate = v.findViewById(R.id.btnUpdate);
        Button btnCacle = v.findViewById(R.id.btnCancle);

        //set len
        tvNgayThi.setText(dsUpdate.getNgayThi());
        tvCaThi.setText(String.valueOf(dsUpdate.getCaThi()));
        tvPhongThi.setText(dsUpdate.getPhongThi());
        tvTenMon.setText(dsUpdate.getTenMon());

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ngay = tvNgayThi.getText().toString();
                int ca = Integer.parseInt(tvCaThi.getText().toString());
                String phongThi = tvPhongThi.getText().toString();
                String tenMon = tvTenMon.getText().toString();

                DanhSach ds = new DanhSach(dsUpdate.getId(),ngay,ca,phongThi,tenMon);

                boolean check = danhSachDAO.updateRow(ds);
                if(check){
                    Toast.makeText(context, "Update thanh cong", Toast.LENGTH_SHORT).show();
                    ((Activity) context).runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            list.clear();
                            list.addAll(danhSachDAO.getList());
                            notifyDataSetChanged();
                        }
                    });
                    dialog.dismiss();
                }
                else
                    Toast.makeText(context, "Update Khong Thanh Cong", Toast.LENGTH_SHORT).show();

            }
        });

        btnCacle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }

    

    void GuiThongBao(DanhSach danhSach) {
//        Intent intentDemo = new Intent(context, MainActivity.class);
//        intentDemo.putExtra("fragmentToLoad", "FragChuyenGiaTuVan");
//        // tạo biến cờ xác định phạm vi hoạt đông
//        intentDemo.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//        //gửi dư liệu vào iNtent để tỏn activity MSG nhận dữ liệu
//        intentDemo.putExtra("dulieu", "Nội dung gửi từ màn NotyfiMSG");
//        // tạo stack để chứa các Activity
//        TaskStackBuilder stackBuilder = TaskStackBuilder.create(context);
//        stackBuilder.addNextIntentWithParentStack(intentDemo);
//        //lấy pendingIntent để gửi Notify
//        PendingIntent pendingIntent = stackBuilder.getPendingIntent(0,
//                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);


        //khởi tạo Layout cho notify
        Notification custemNotify = new Notification.Builder(
                context, NotifyConfig.CHANEL_ID
        )
                .setSmallIcon(R.drawable.thongbao)
                .setContentTitle("Đã Xoá")
                .setContentText(danhSach.getTenMon())
//                .setContentIntent(pendingIntent) // cho phép gọi Activity
                .setColor(Color.RED)
                .build();
        // khởi tạo trình quản lú notify
        NotificationManagerCompat notificationManagerCompat =
                NotificationManagerCompat.from(context);
        // Kiểm tra quyền gửi thông báo đã được cấp hay chưa
        if (ActivityCompat.checkSelfPermission(context,
                Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            //chưa được cấp quyền
            ActivityCompat.requestPermissions((Activity) context,
                    new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                    999);

            // thoát khơi rhamf
            return;
        } else {
            // đã cấp quyền
            int id_notify = (int) new Date().getTime(); // tạo chuỗi số tránh trùng
            // hiển thị notify
            notificationManagerCompat.notify(id_notify,custemNotify);

        }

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
