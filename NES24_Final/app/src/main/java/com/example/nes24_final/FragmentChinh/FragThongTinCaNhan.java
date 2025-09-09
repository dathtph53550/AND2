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
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nes24_final.Adapter.AdapterThongTinCaNhan;
import com.example.nes24_final.DAO.ThongTinDAO;
import com.example.nes24_final.DTO.BietOn;
import com.example.nes24_final.DTO.ThongTin;
import com.example.nes24_final.R;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FragThongTinCaNhan extends Fragment {

    RecyclerView rycThongTin;
    AdapterThongTinCaNhan adapterThongTinCaNhan;
    ArrayList<ThongTin> list;
    ThongTinDAO thongTinDAO;

    String email = "";
    Button btnCapNhatThongTin;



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

        Log.d("eeeeee", "onCreateView: " + tt.getEmail());
        Log.d("email", "onCreateView: "+ email);
//        DialogCapNhap(tt,email);
        return inflater.inflate(R.layout.fragment_thongtincanhan,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        //anh xa
        rycThongTin = view.findViewById(R.id.rycThongTin);
        // adapter
        thongTinDAO = new ThongTinDAO(getContext());
        Log.d("email", "onCreateView: "+ email);
        list = thongTinDAO.getListMoi(email);
        adapterThongTinCaNhan = new AdapterThongTinCaNhan(getContext(),list,thongTinDAO,email);
        rycThongTin.setAdapter(adapterThongTinCaNhan);

//        btnCapNhatThongTin.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                ThongTin tt = new ThongTin();
//                DialogThayDoi(tt);
//            }
//        });

    }

    public void DialogCapNhap(ThongTin thongTinUpdate,String email){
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
                String chieuCao = edtChieuCao.getText().toString();
                String canNang = edtCanNang.getText().toString();
                String gioiTinh = edtGioiTinh.getText().toString();

                if(!isValidDecimalWithM(chieuCao)){
                    Toast.makeText(getContext(), "Vui lòng nhập chiều cao theo mét ví dụ : 1.65", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(Integer.parseInt(canNang) > 140){
                    Toast.makeText(getContext(), "Cân nặng quá lớn !!", Toast.LENGTH_SHORT).show();
                    return;
                }

                ThongTin thongTin = new ThongTin(chieuCao,canNang,gioiTinh);
                thongTin.setEmail(email);

                thongTinDAO = new ThongTinDAO(getContext());

                boolean check = thongTinDAO.updateRow(thongTin);
                Log.d("lozzz", "onClick: " + check);
                if (check){
                    Toast.makeText(getContext(), "Update thanh cong", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(thongTinDAO.getListMoi(email));
                    adapterThongTinCaNhan.notifyDataSetChanged();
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

    public void DialogThayDoi(ThongTin ttUpdate){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_thay_doi_thong_tin,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();

        //anh xa
        EditText edtUser = v.findViewById(R.id.edtUsername);
        EditText edtEmail = v.findViewById(R.id.edtEmail);
        EditText edtChieuCao = v.findViewById(R.id.edtChieuCao);
        EditText edtCanNang = v.findViewById(R.id.edtCanNang);
        EditText edtGioiTinh = v.findViewById(R.id.edtGioiTinh);
        Button btnCapNhatThongTin = v.findViewById(R.id.btnCapNhatThongTin);

        //set du lieu
        edtUser.setText(ttUpdate.getUsername());
        edtEmail.setText(ttUpdate.getEmail());
        edtChieuCao.setText(ttUpdate.getChieuCao());
        edtCanNang.setText(ttUpdate.getCanNang());
        edtGioiTinh.setText(ttUpdate.getGioiTinh());

        btnCapNhatThongTin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = edtUser.getText().toString();
                String email = edtEmail.getText().toString();
                String chieucaoStr = edtChieuCao.getText().toString();
                String cannangStr = edtCanNang.getText().toString();
                String gioitinh = edtGioiTinh.getText().toString();

                if(user.length() < 1){
                    Toast.makeText(getContext(), "Vui long nhập đúng !1", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(!isValidEmail(email)){
                    Toast.makeText(getContext(), "Vui lòng nhập đúng định dạng email", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(!isValidDecimalWithM(chieucaoStr)){
                    Toast.makeText(getContext(), "Vui lòng nhập chiều cao theo mét ví dụ : 1.65", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(Integer.parseInt(cannangStr) > 140){
                    Toast.makeText(getContext(), "Cân nặng quá lớn !!", Toast.LENGTH_SHORT).show();
                    return;
                }

                double chieuCao = Double.parseDouble(chieucaoStr);
                double canNang = Double.parseDouble(cannangStr);
                double BMI = canNang / (chieuCao * chieuCao);
                String BMIFormatted = String.format("%.2f", BMI);

                ThongTin tt = new ThongTin(ttUpdate.getId(),user,email,ttUpdate.getMatkhau(),ttUpdate.getId(),chieucaoStr,cannangStr,gioitinh,BMIFormatted);
                boolean check = thongTinDAO.updateRowThongTin(tt);
                if(check){
                    Toast.makeText(getContext(), "Update thanh cong", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(thongTinDAO.getListMoi(tt.getEmail()));
                    adapterThongTinCaNhan.notifyDataSetChanged();
                    dialog.dismiss();
                }
                else
                    Toast.makeText(getContext(), "Update khong thanh cong", Toast.LENGTH_SHORT).show();


            }
        });

        dialog.show();


    }



    public boolean isValidEmail(String email) {
        String emailPattern = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
        return email.matches(emailPattern);
    }

    public static boolean isValidDecimalWithM(String input) {
        String regex = "^\\d+\\.\\d{2}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        return matcher.matches();
    }
}
