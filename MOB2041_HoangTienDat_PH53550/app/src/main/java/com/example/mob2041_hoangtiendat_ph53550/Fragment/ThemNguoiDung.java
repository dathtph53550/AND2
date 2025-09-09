package com.example.mob2041_hoangtiendat_ph53550.Fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mob2041_hoangtiendat_ph53550.DAO.ThuThuDAO;
import com.example.mob2041_hoangtiendat_ph53550.DangKy;
import com.example.mob2041_hoangtiendat_ph53550.DangNhap;
import com.example.mob2041_hoangtiendat_ph53550.Models.ThuThu;
import com.example.mob2041_hoangtiendat_ph53550.R;

public class ThemNguoiDung extends Fragment {
    ThuThuDAO thuThuDAO;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_themnguoidung,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        EditText edtEmail = view.findViewById(R.id.edtEmail);
        EditText edtPass = view.findViewById(R.id.edtPass);
        EditText edtRe_pass = view.findViewById(R.id.edtRe_pass);
        EditText edtFullname = view.findViewById(R.id.edtFullname);
        Button btnRegister = view.findViewById(R.id.btnRegister);
        Button btnBack = view.findViewById(R.id.btnHuy);

        thuThuDAO = new ThuThuDAO(getContext());
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edtEmail.setText("");
                edtPass.setText("");
                edtRe_pass.setText("");
                edtFullname.setText("");
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String pass = edtPass.getText().toString();
                String re_pass = edtRe_pass.getText().toString();


                if( !pass.equals(re_pass)){
                    Toast.makeText(getContext(), "Mat khau khong trung nhau", Toast.LENGTH_SHORT).show();
                }
                else {
                    String user = edtEmail.getText().toString();
                    String name = edtFullname.getText().toString();

//                    if(!isValidEmail(user)){
//                        Toast.makeText(getContext(), "Vui lòng nhập đúng định dạng email", Toast.LENGTH_SHORT).show();
//                        return;
//                    }


                    ThuThu tt = new ThuThu(user,name,pass);
                    boolean check = thuThuDAO.dangKyTaiKhoan(tt);
                    if(check){
                        Toast.makeText(getContext(), "Đăng Ký Thành Công !!", Toast.LENGTH_SHORT).show();
                        edtEmail.setText("");
                        edtPass.setText("");
                        edtRe_pass.setText("");
                        edtFullname.setText("");
                    }
                    else {
                        Toast.makeText(getContext(), "Đăng Ký Thất Bại !!", Toast.LENGTH_SHORT).show();
                    }


                }
            }
        });
    }

    public boolean isValidEmail(String email) {
        String emailPattern = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
        return email.matches(emailPattern);
    }
}
