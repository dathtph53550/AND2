package com.example.demodrawernavigation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class Frag01  extends Fragment {
    TextView tv01;
    Button btn01;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        //hàm load layout cho fragment, loại bỏ lệnh return mặc định
//        return super.onCreateView(inflater, container, savedInstanceState);
        // viết lệnh return mới
        return inflater.inflate(R.layout.layout_frag01,container,false);
    }

    //ham 2

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //Anh xa cac view
        tv01 = view.findViewById(R.id.tv01);
        btn01 = view.findViewById(R.id.btn01);
        // xu ly bam nut

        btn01.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getContext(), "Bam Frag011111", Toast.LENGTH_SHORT).show();
                tv01.setText("Da Bam Nut O Frag01");

                // gui du lieu sang activity
//                ((MainActivity)getActivity()).NhanChuoi("frag 00111 --- ABC");
            }
        });
    }

    // định nghĩa hàm nhận dữ liệu
    public void NhanDuLieuChuoi(String chuoi){
        tv01.setText("Du Lieu tu Activity : " + chuoi);
    }

}
