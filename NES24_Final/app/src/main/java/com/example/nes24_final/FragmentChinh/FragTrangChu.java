package com.example.nes24_final.FragmentChinh;

import android.app.Activity;
import android.app.AlertDialog;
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

import com.example.nes24_final.Adapter.AdapterCongViec;
import com.example.nes24_final.DAO.CongViecDAO;
import com.example.nes24_final.DTO.CongViec;
import com.example.nes24_final.DTO.ThongTin;
import com.example.nes24_final.R;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FragTrangChu extends Fragment {



    RecyclerView rycCongViec;
    Button btnAdd;
    String email = "";
    ArrayList<CongViec> list;
    CongViecDAO congViecDAO;
    AdapterCongViec adapter;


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
        return inflater.inflate(R.layout.fragment_trangchu,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //anh xa
        rycCongViec = view.findViewById(R.id.rycCongViec);
        btnAdd = view.findViewById(R.id.btnAdd);
        //up len list
        congViecDAO = new CongViecDAO(getContext());
        list = congViecDAO.getListMail(email);
        adapter = new AdapterCongViec(getContext(),list,congViecDAO);
        rycCongViec.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CongViec cv = new CongViec();
                DialogThemCongViec(cv);
            }
        });
    }

    public void DialogThemCongViec(CongViec cv){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_congviec_them,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //
        EditText edtNgay = v.findViewById(R.id.edtNgay);
        EditText edtTenCongViec = v.findViewById(R.id.edtTenCongViec);
        Button btnThem = v.findViewById(R.id.btnThem);
        Button btnCancle = v.findViewById(R.id.btnCancle);

        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ngay = edtNgay.getText().toString();
                String tenCongViec = edtTenCongViec.getText().toString();

                if(!isValidDate(ngay)){
                    Toast.makeText(getContext(), "Vui lòng nhập đúng định dạng DD/MM/YYYY", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(tenCongViec.length() < 1){
                    Toast.makeText(getContext(), "Vui lòng nhập công việc >= 1 kí tự", Toast.LENGTH_SHORT).show();
                    return;
                }

                cv.setNgayThang(ngay);
                cv.setTenCongViec(tenCongViec);
                cv.setEmail(email);

                int res = congViecDAO.addRow(cv);
                if(res > 0){
                    list.add(cv); // Thêm mục mới vào danh sách
                    rycCongViec.post(new Runnable() {
                        @Override
                        public void run() {
                            list.clear();
                            list.addAll(congViecDAO.getListMail(email));
                            adapter.notifyItemInserted(list.size() - 1); // Cập nhật mục mới vào RecyclerView
                            rycCongViec.scrollToPosition(list.size() - 1); // Cuộn đến mục mới
                            Log.d("zzzzz", "Item được thêm ở vị trí : " + (list.size() - 1));
                        }
                    });

                    Toast.makeText(getContext(), "Them thanh cong", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                }
                else
                    Toast.makeText(getContext(), "Thêm không thành công", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public boolean isValidEmail(String email) {
        String emailPattern = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
        return email.matches(emailPattern);
    }

    public boolean isValidDate(String date) {
        String regex = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(date);
        return matcher.matches();
    }

}
