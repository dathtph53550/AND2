package com.example.nes24_final.FragmentCon;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;

import com.example.nes24_final.Activity.ChuyenGia;
import com.example.nes24_final.Activity.ThongBaoTuVan;
import com.example.nes24_final.DAO.TuVanDAO;
import com.example.nes24_final.DTO.TuVan;
import com.example.nes24_final.FragmentChinh.FragChuyenGiaTuVan;
import com.example.nes24_final.NotifyConfig;
import com.example.nes24_final.R;

import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FragGuiTuVan extends Fragment {

    Button btnGui;

    String email = "";
    ArrayList<TuVan> list;
    TuVanDAO tuVanDAO;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Bundle bundle = getArguments();
            email = bundle.getString("EMAIL");
            Log.d("kakakakakak", "onCreateView: " + email);

        return inflater.inflate(R.layout.fragment_guituvan,container,false);
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //anh xa
        btnGui = view.findViewById(R.id.btnGui);

        list = new ArrayList<>();

        btnGui.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TuVan tv = new TuVan();
                DialogGuiTuVan(tv);
            }
        });
    }

    public void DialogGuiTuVan(TuVan tv){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_guituvan,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText edtNgayTuVan = v.findViewById(R.id.edtNgayTuVan);
        EditText edtNoiDungTuVan = v.findViewById(R.id.edtNoiDungTuVan);
        Button btnGuiTuVan = v.findViewById(R.id.btnGuiTuVan);

        btnGuiTuVan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ngay = edtNgayTuVan.getText().toString();
                String noiDung = edtNoiDungTuVan.getText().toString();
                if(!isValidDate(ngay)){
                    Toast.makeText(getContext(), "Vui lòng nhập đúng định dạng ngày tháng năm !!", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if (noiDung.length() < 1){
                    Toast.makeText(getContext(), "Vui lòng nhập nội dung > 1 kí tự !!", Toast.LENGTH_SHORT).show();
                    return;
                }
                tuVanDAO = new TuVanDAO(getContext());
                int idChuyenGia = tuVanDAO.getRandomIdChuyenGia("Chuyên Gia");
                Log.d("iiiiiiiii", "onClick: "+ idChuyenGia);
//                tv = new TuVan(tv.getId(), tv.getUser(),tv.getEmail(),tv.getIdNguoiGui(),tv.getIdChuyenGia(),ngay,noiDung);
                int id = tuVanDAO.getUserIdByEmail(email);
                Log.d("iiiiiiiiiiii", "onClick: "+ id);
                if(idChuyenGia != -1 && id != -1){
                    tv.setIdUser(id);
                    tv.setNgayGui(ngay);
                    tv.setNoiDung(noiDung);
                    tv.setIdNguoiGui(id);
                    tv.setIdChuyenGia(idChuyenGia);
                }
                int res = tuVanDAO.addRow(tv);
                if(res > 0){
                    list.add(tv);
                    list.clear();
                    list.addAll(tuVanDAO.getListMoi());
                    Toast.makeText(getContext(), "Thêm Thành Công", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                }
                else {
                    Toast.makeText(getContext(), "Thêm không thành công", Toast.LENGTH_SHORT).show();
                }

                GuiThongBao(tv);
            }
        });
    }

    void GuiThongBao(TuVan tuVan) {
        //Khai bao Intent để chạy activity MSG khi người dùng bấm vào
        Intent intentDemo = new Intent(getContext(), ThongBaoTuVan.class);
        intentDemo.putExtra("fragmentToLoad", "FragChuyenGiaTuVan");
        // tạo biến cờ xác định phạm vi hoạt đông
        intentDemo.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        //gửi dư liệu vào iNtent để tỏn activity MSG nhận dữ liệu
        intentDemo.putExtra("dulieu", "Nội dung gửi từ màn NotyfiMSG");
        // tạo stack để chứa các Activity
        TaskStackBuilder stackBuilder = TaskStackBuilder.create(getContext());
        stackBuilder.addNextIntentWithParentStack(intentDemo);
        //lấy pendingIntent để gửi Notify
        PendingIntent pendingIntent = stackBuilder.getPendingIntent(0,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Bitmap anh = BitmapFactory.decodeResource(getResources(), R.drawable.pic1);

        //khởi tạo Layout cho notify
        Notification custemNotify = new Notification.Builder(
                getContext(), NotifyConfig.CHANEL_ID
        )
                .setSmallIcon(R.drawable.thongbao)
                .setContentTitle("ID Người Gửi : " + String.valueOf(tuVan.getIdUser()))
                .setContentText(tuVan.getNoiDung())
                .setContentIntent(pendingIntent) // cho phép gọi Activity
                .setStyle(new Notification.BigPictureStyle().bigPicture(anh).bigLargeIcon(anh))
                .setLargeIcon(anh)
                .setColor(Color.RED)
                .build();
        // khởi tạo trình quản lú notify
        NotificationManagerCompat notificationManagerCompat =
                NotificationManagerCompat.from(getContext());
        // Kiểm tra quyền gửi thông báo đã được cấp hay chưa
        if (ActivityCompat.checkSelfPermission(getContext(),
                Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            //chưa được cấp quyền
            ActivityCompat.requestPermissions(getActivity(),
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

    public boolean isValidDate(String date) {
        String regex = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(date);
        return matcher.matches();
    }


}
