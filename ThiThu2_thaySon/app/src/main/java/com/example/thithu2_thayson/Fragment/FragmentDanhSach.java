package com.example.thithu2_thayson.Fragment;

import android.app.Activity;
import android.app.AlertDialog;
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
import androidx.recyclerview.widget.RecyclerView;

import com.example.thithu2_thayson.Adapter.DanhSachAdapter;
import com.example.thithu2_thayson.DAO.DanhSachDAO;
import com.example.thithu2_thayson.DTO.DanhSach;
import com.example.thithu2_thayson.R;

import java.util.ArrayList;

public class FragmentDanhSach extends Fragment {

    RecyclerView ryc;
    Button btnThem;
    ArrayList<DanhSach> list;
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
        btnThem = view.findViewById(R.id.btnThem);
        ryc = view.findViewById(R.id.ryc);
        danhSachDAO = new DanhSachDAO(getContext());
        list = danhSachDAO.getList();
        adapter = new DanhSachAdapter(getContext(),list,danhSachDAO);
        ryc.setAdapter(adapter);

        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DanhSach ds = new DanhSach();
                DialogThemDanhSach(ds);
            }
        });
    }


    public void DialogThemDanhSach(DanhSach ds){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_themdanhsach,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText edtNgayThi = v.findViewById(R.id.edtNgayThi);
        EditText edtCaThi = v.findViewById(R.id.edtCaThi);
        EditText edtPhongThi = v.findViewById(R.id.edtPhongThi);
        EditText edtTenMon = v.findViewById(R.id.edtTenMon);
        Button btnThem = v.findViewById(R.id.btnThem);

        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ngay = edtNgayThi.getText().toString();
                String caThi = edtCaThi.getText().toString();
                String phongThi = edtPhongThi.getText().toString();
                String tenMon = edtTenMon.getText().toString();

                ds.setNgayThi(ngay);
                ds.setId(ds.getId());
                ds.setCaThi(Integer.parseInt(caThi));
                ds.setPhongThi(phongThi);
                ds.setTenMon(tenMon);

                int res = danhSachDAO.AddRow(ds);

                if (res > 0){
                    Toast.makeText(getContext(), "Them thanh cong", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(danhSachDAO.getList());
                    adapter.notifyDataSetChanged();
                    dialog.dismiss();
                }
                else {
                    Toast.makeText(getContext(), "Them khong thanh cong !!!", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}
