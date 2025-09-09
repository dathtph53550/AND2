package com.example.duanmau.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.duanmau.Adapter.SachAdapter;
import com.example.duanmau.DAO.SachDAO;
import com.example.duanmau.DTO.Sach;
import com.example.duanmau.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class QuanLySach extends Fragment {

    RecyclerView ryc;
    SachDAO sachDAO;
    ArrayList<Sach> list;
    SachAdapter adapter;
    FloatingActionButton btnAdd;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_quanlysach,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ryc = view.findViewById(R.id.rycLoaiSach);
        btnAdd = view.findViewById(R.id.floatadd);

        sachDAO = new SachDAO(getContext());
        list = sachDAO.getDanhSach();
        adapter = new SachAdapter(getContext(),list,sachDAO);
        ryc.setAdapter(adapter);
    }
}
