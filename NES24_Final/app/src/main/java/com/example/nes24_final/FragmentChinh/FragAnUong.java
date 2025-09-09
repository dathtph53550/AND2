package com.example.nes24_final.FragmentChinh;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.nes24_final.DAO.ThongTinDAO;
import com.example.nes24_final.DTO.ThongTin;
import com.example.nes24_final.R;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FragAnUong extends Fragment {

    TextView tvBMI;
    Button btnLoiKhuyen;

    ThongTinDAO thongTinDAO;
    String email = "";
    String bmi;
    String chieuCao,canNang,gioiTinh;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Bundle nhanEmail = getArguments();
        ThongTin tt = new ThongTin();
        if(nhanEmail != null){
            email = nhanEmail.getString("EMAIL");
            tt.setEmail(email);
        }
        email = tt.getEmail();
        thongTinDAO = new ThongTinDAO(getContext());
        boolean chieuCao = thongTinDAO.isColumnValueCHIEUCAO(email);
        boolean canNang = thongTinDAO.isColumnValueCANNANG(email);
        boolean gioiTinh = thongTinDAO.isColumnValueGIOITINH(email);
        if(chieuCao == true || canNang == true || gioiTinh == true){
            DialogCapNhap(tt,email);
        }
//        bmi = thongTinDAO.getBMI(email);
        return inflater.inflate(R.layout.fragment_an_uong,container,false);
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        tvBMI = view.findViewById(R.id.tvBMI);
        btnLoiKhuyen = view.findViewById(R.id.btnLoiKhuyen);
        thongTinDAO = new ThongTinDAO(getContext());
        tvBMI.setText(bmi);
        btnLoiKhuyen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(Double.parseDouble(bmi) > 0 && Double.parseDouble(bmi) < 18.5){
                    DialogGay();
                }
                else if(Double.parseDouble(bmi) > 18.5 && Double.parseDouble(bmi) < 25 ){
                    DialogBinhThuong();
                }
                else if(Double.parseDouble(bmi) > 25 && Double.parseDouble(bmi) < 30){
                    DialogThuaCan();
                }
                else if(Double.parseDouble(bmi) > 30  && Double.parseDouble(bmi) < 70){
                    DialogBeoPhi();
                }
                else {
                    Toast.makeText(getContext(), "Lỗi !!!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void DialogCapNhap(ThongTin thongTinUpdate, String email){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_them_chi_so,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText edtChieuCao = v.findViewById(R.id.edtChieuCao);
        EditText edtCanNang = v.findViewById(R.id.edtCanNang);
        EditText edtGioiTinh = v.findViewById(R.id.edtGioiTinh);
        Button btnCapNhat = v.findViewById(R.id.btnCapNhatThongTin);

        btnCapNhat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chieuCao = edtChieuCao.getText().toString();
                canNang = edtCanNang.getText().toString();
                gioiTinh = edtGioiTinh.getText().toString();

                if(!isValidDecimalWithM(chieuCao)){
                    Toast.makeText(getContext(), "Vui lòng nhập chiều cao theo mét ví dụ 1.65", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if (Integer.parseInt(canNang) > 140){
                    Toast.makeText(getContext(), "Cân Nặng Quá Lớn !!", Toast.LENGTH_SHORT).show();
                    return;
                }

                ThongTin thongTin = new ThongTin(chieuCao,canNang,gioiTinh);
                thongTin.setEmail(email);

                thongTinDAO = new ThongTinDAO(getContext());

                boolean check = thongTinDAO.updateRow(thongTin);
                Log.d("lozzz", "onClick: " + check);
                if (check){
                    Toast.makeText(getContext(), "Update thanh cong", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                }
                else {
                    Toast.makeText(getContext(), "Update that bai", Toast.LENGTH_SHORT).show();
                }

            }
        });

        edtGioiTinh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String[] mucDoCongViec = {"Nam","Nữ"};
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                builder.setTitle("Chọn Giới Tính");
                builder.setItems(mucDoCongViec, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        edtGioiTinh.setText(mucDoCongViec[which]);
                    }
                });
                AlertDialog alertDialog = builder.create();
                alertDialog.show();
            }
        });
    }

    public static boolean isValidDecimalWithM(String input) {
        String regex = "^\\d+\\.\\d{2}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        return matcher.matches();
    }

    public void DialogGay(){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_bmi_gay,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.setCancelable(false);
        dialog.show();

        //anh xa
        Button btnDaDoc = v.findViewById(R.id.btnDaDoc);
        btnDaDoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }

    public void DialogBinhThuong(){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_bmi_binhthuong,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.setCancelable(false);
        dialog.show();

        //anh xa
        Button btnDaDoc = v.findViewById(R.id.btnDaDoc);

        btnDaDoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

    }

    public void DialogThuaCan(){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_thuacan,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.setCancelable(false);
        dialog.show();

        //anh xa
        Button btnDaDoc = v.findViewById(R.id.btnDaDoc);

        btnDaDoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }

    public void DialogBeoPhi(){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_beophi,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.setCancelable(false);
        dialog.show();

        //anh xa
        Button btnDaDoc = v.findViewById(R.id.btnDaDoc);

        btnDaDoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }
}
