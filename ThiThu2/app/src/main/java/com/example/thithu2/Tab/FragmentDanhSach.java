package com.example.thithu2.Tab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thithu2.Adapter.DanhSachAdapter;
import com.example.thithu2.DAO.DanhSachDAO;
import com.example.thithu2.DTO.DanhSach;
import com.example.thithu2.R;

import java.util.ArrayList;

public class FragmentDanhSach extends Fragment {

    ArrayList<DanhSach> list;
    RecyclerView ryc;
    DanhSachDAO danhSachDAO;
    DanhSachAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_danhsach,container,false);
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ryc = view.findViewById(R.id.ryc);
        danhSachDAO = new DanhSachDAO(getContext());
        list = danhSachDAO.getList();
        adapter = new DanhSachAdapter(getContext(),list,danhSachDAO);
        ryc.setAdapter(adapter);

    }
}
