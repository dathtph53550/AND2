package com.example.nes24_final.Adapter;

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
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.nfc.Tag;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nes24_final.Activity.ThongBaoTuVan;
import com.example.nes24_final.Activity.User;
import com.example.nes24_final.DAO.BietOnDAO;
import com.example.nes24_final.DTO.BietOn;
import com.example.nes24_final.DTO.TuVan;
import com.example.nes24_final.NotifyConfig;
import com.example.nes24_final.R;

import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RecyclerBietOnAdapter extends RecyclerView.Adapter<RecyclerBietOnAdapter.BietOnHolder> {
    Context context;
    ArrayList<BietOn> list;
    public final BietOnDAO bietOnDAO;

    public RecyclerBietOnAdapter(Context context, ArrayList<BietOn> list, BietOnDAO bietOnDAO) {
        this.context = context;
        this.list = list;
        this.bietOnDAO = bietOnDAO;
    }

    @NonNull
    @Override
    public BietOnHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_recyler_bieton,parent,false);
        return new BietOnHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull BietOnHolder holder, int position) {
        BietOn bietOn = list.get(position);
        holder.tvNgay.setText(bietOn.getNgayGio());
        holder.tvNoiDung.setText(bietOn.getNoiDung());
        //
        holder.imgSua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                BietOn bietOn1 = list.get(position);
                DialogUpdateBietOn(bietOn);
            }
        });

        holder.imgXoa.setOnClickListener(new View.OnClickListener() {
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
                        int id = list.get(holder.getAdapterPosition()).getId();
                        boolean check = bietOnDAO.deleteRow(bietOn);
                        if(check){
                            Toast.makeText(context, "Xoa Thanh cong", Toast.LENGTH_SHORT).show();
//                            list.clear();
//                            list = toDoDao.getList();
//                            notifyDataSetChanged();

                            list.remove(holder.getAdapterPosition());
                            notifyItemRemoved(holder.getAdapterPosition());
                            GuiThongBao(bietOn);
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

    public void DialogUpdateBietOn(BietOn bietOnUpdate){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_update_bieton,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();

        //Anh xa
        EditText edtNgay = v.findViewById(R.id.edtNgay);
        EditText edtNoiDung = v.findViewById(R.id.edtNoiDung);
        Button btnSua = v.findViewById(R.id.btnSua);
        Button btnCancle = v.findViewById(R.id.btnCancle);

        // set len
        edtNgay.setText(bietOnUpdate.getNgayGio());
        edtNoiDung.setText(bietOnUpdate.getNoiDung());

        btnSua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ngay = edtNgay.getText().toString();
                String noidung = edtNoiDung.getText().toString();
                BietOn bietOn = new BietOn(bietOnUpdate.getId(),ngay,noidung,bietOnUpdate.getId_user());
                boolean check = bietOnDAO.updateRow(bietOn);
                if(check){
                    if(noidung.length() < 1){
                        Toast.makeText(context, "Nội dung phải có ít nhất 1 ký tự", Toast.LENGTH_SHORT).show();
                    }
                    if(!isValidDate(ngay)){
                        Toast.makeText(context, "Định dạng ngày tháng năm không phù hợp", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Toast.makeText(context, "Update thanh cong", Toast.LENGTH_SHORT).show();
                    ((Activity) context).runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            list.clear();
                            list.addAll(bietOnDAO.getList());
                            notifyDataSetChanged();
                        }
                    });
                    dialog.dismiss();
                }
                else {
                    Toast.makeText(context, "Update That Bai", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnCancle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();

    }

    public boolean isValidDate(String date) {
        String regex = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(date);
        return matcher.matches();
    }

    void GuiThongBao(BietOn bietOn) {
        //Khai bao Intent để chạy activity MSG khi người dùng bấm vào
        Intent intentDemo = new Intent(context, User.class);
        intentDemo.putExtra("fragmentToLoad", "FragChuyenGiaTuVan");
        // tạo biến cờ xác định phạm vi hoạt đông
        intentDemo.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        //gửi dư liệu vào iNtent để tỏn activity MSG nhận dữ liệu
        intentDemo.putExtra("dulieu", "Nội dung gửi từ màn NotyfiMSG");
        // tạo stack để chứa các Activity
        TaskStackBuilder stackBuilder = TaskStackBuilder.create(context);
        stackBuilder.addNextIntentWithParentStack(intentDemo);
        //lấy pendingIntent để gửi Notify
        PendingIntent pendingIntent = stackBuilder.getPendingIntent(0,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);


        //khởi tạo Layout cho notify
        Notification custemNotify = new Notification.Builder(
                context, NotifyConfig.CHANEL_ID
        )
                .setSmallIcon(R.drawable.thongbao)
                .setContentTitle("Đã Xoá")
                .setContentText(bietOn.getNoiDung())
                .setContentIntent(pendingIntent) // cho phép gọi Activity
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
            notificationManagerCompat.notify(id_notify, custemNotify);

        }

    }


    @Override
    public int getItemCount() {
        return list.size();
    }

    class BietOnHolder extends RecyclerView.ViewHolder {
        TextView tvNgay,tvNoiDung;
        ImageView imgSua,imgXoa;
        public BietOnHolder(@NonNull View itemView) {
            super(itemView);
            tvNgay = itemView.findViewById(R.id.tvNgay);
            tvNoiDung = itemView.findViewById(R.id.tvNoiDung);
            imgSua = itemView.findViewById(R.id.btnSua);
            imgXoa = itemView.findViewById(R.id.btnDelete);
        }
    }




}
