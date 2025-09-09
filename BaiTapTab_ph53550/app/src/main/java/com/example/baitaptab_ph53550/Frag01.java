package com.example.baitaptab_ph53550;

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

import com.example.baitaptab_ph53550.Adapter.TheLoaiAdapter;
import com.example.baitaptab_ph53550.DAO.TheLoaiDAO;
import com.example.baitaptab_ph53550.DTO.TheLoai;

import java.util.ArrayList;

public class Frag01 extends Fragment {

    EditText edtTenTheLoai;
    Button btnThem;
    RecyclerView ryclDanhSach;
    TheLoaiDAO theLoaiDAO;
    ArrayList<TheLoai> list;
    TheLoaiAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.layout_frag01,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //anh xa
        edtTenTheLoai = view.findViewById(R.id.edtTheLoai);
        btnThem = view.findViewById(R.id.btnThemMoi);
        ryclDanhSach = view.findViewById(R.id.rcyTheLoai);
        //
        theLoaiDAO = new TheLoaiDAO(getContext());
        list = theLoaiDAO.getList();
        adapter = new TheLoaiAdapter(getContext(),list,theLoaiDAO);
        ryclDanhSach.setAdapter(adapter);



        //btnThem
        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ten = edtTenTheLoai.getText().toString();
                TheLoai tl = new TheLoai();
                tl.setTenTheLoai(ten);

                int res = theLoaiDAO.AddRow(tl);
                if(res > 0){
                    list.add(tl); // Thêm mục mới vào danh sách
                    ryclDanhSach.post(new Runnable() {
                        @Override
                        public void run() {
                            list.clear();
                            list.addAll(theLoaiDAO.getList());
                            adapter.notifyItemInserted(list.size() - 1); // Cập nhật mục mới vào RecyclerView
                            ryclDanhSach.scrollToPosition(list.size() - 1); // Cuộn đến mục mới
                            Toast.makeText(getContext(), "Them Thanh Cong", Toast.LENGTH_SHORT).show();
                            Log.d("zzzzzz", "Item được thêm ở vị trí : " + (list.size() - 1));
                        }
                    });
                }
            }
        });
    }
}
