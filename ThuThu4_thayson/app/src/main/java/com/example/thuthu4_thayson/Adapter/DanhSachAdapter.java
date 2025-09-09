package com.example.thuthu4_thayson.Adapter;


import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thuthu4_thayson.DAO.DanhSachDAO;
import com.example.thuthu4_thayson.DTO.DiemDanh;
import com.example.thuthu4_thayson.NotifiConfig;
import com.example.thuthu4_thayson.NotifyConfig;
import com.example.thuthu4_thayson.R;

import java.util.ArrayList;
import java.util.Date;

public class DanhSachAdapter extends RecyclerView.Adapter<DanhSachAdapter.DanhSachHolder> {

    public static final String CHANEL_ID = "DanhSach_CHANEL";

    Context context;
    ArrayList<DiemDanh> list;
    DanhSachDAO danhSachDAO;

    public DanhSachAdapter(Context context, ArrayList<DiemDanh> list, DanhSachDAO danhSachDAO) {
        this.context = context;
        this.list = list;
        this.danhSachDAO = danhSachDAO;
//        createNotificationChannel();
    }

    @NonNull
    @Override
    public DanhSachHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new DanhSachHolder(((Activity) context).getLayoutInflater().inflate(R.layout.recycler_layout, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull DanhSachHolder holder, int position) {
        danhSachDAO = new DanhSachDAO(context);
        DiemDanh diemDanh = list.get(position);
        holder.tvMa.setText("Ma SV: " + diemDanh.getMasv());
        holder.tvTen.setText("Ten SV :" + diemDanh.getHoTen());
        holder.tvTongVang.setText("Buoi Vang : " + diemDanh.getTongVang());

        holder.btnXoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Xoa");
                builder.setMessage("Ban co muon xoa khong ???");

                builder.setNegativeButton("Khong", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });


                builder.setPositiveButton("Co", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        boolean check = danhSachDAO.deleteRow(diemDanh);
                        if (check) {
                            Toast.makeText(context, "Xoa thanh cong ", Toast.LENGTH_SHORT).show();
                            list.clear();
                            list.addAll(danhSachDAO.getList());
                            notifyDataSetChanged();
//                            showNotification(diemDanh);
                            GuiThongBao();
                        } else {
                            Toast.makeText(context, "Xoa that bai !!!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });

    }

    void GuiThongBao() {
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
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("Đã Xoá")
                .setContentText("Xoa Roi")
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


    @Override
    public int getItemCount() {
        return list.size();
    }

    class DanhSachHolder extends RecyclerView.ViewHolder {

        TextView tvMa, tvTen, tvTongVang;
        Button btnXoa;

        public DanhSachHolder(@NonNull View itemView) {
            super(itemView);
            tvMa = itemView.findViewById(R.id.tvMa);
            tvTen = itemView.findViewById(R.id.tvTen);
            tvTongVang = itemView.findViewById(R.id.tvBuoiVang);
            btnXoa = itemView.findViewById(R.id.btnXoa);
        }
    }

//    public void createNotificationChannel() {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//            CharSequence name = "DanhSach Channel";
//            String description = "Channel cho thong bao danh sach";
//            int importance = NotificationManager.IMPORTANCE_DEFAULT;
//            NotificationChannel channel = new NotificationChannel(CHANEL_ID, name, importance);
//            channel.setDescription(description);
//            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
//            notificationManager.createNotificationChannel(channel);
//        }
//    }

//    public void showNotification(DiemDanh diemDanh) {
//        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANEL_ID)
//                .setSmallIcon(R.mipmap.ic_launcher)
//                .setContentText("Ban Da Xoa Thanh Cong ")
//                .setContentTitle("Xoa nhan vien")
//                .setAutoCancel(true)
//                .setPriority(NotificationCompat.PRIORITY_DEFAULT);
//        NotificationManagerCompat notificationManagerCompat = NotificationManagerCompat.from(context);
//        if (ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
//            // TODO: Consider calling
//            //    ActivityCompat#requestPermissions
//            // here to request the missing permissions, and then overriding
//            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
//            //                                          int[] grantResults)
//            // to handle the case where the user grants the permission. See the documentation
//            // for ActivityCompat#requestPermissions for more details.
//            return;
//        }
//        notificationManagerCompat.notify(1, builder.build());
//    }
}
