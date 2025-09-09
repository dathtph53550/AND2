package com.example.thuthu4_thayson.Tab;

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

import com.example.thuthu4_thayson.Adapter.DanhSachAdapter;
import com.example.thuthu4_thayson.DAO.DanhSachDAO;
import com.example.thuthu4_thayson.DTO.DiemDanh;
import com.example.thuthu4_thayson.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class FragmentDanhSach extends Fragment {

    RecyclerView ryc;
    FloatingActionButton btnAdd;
    ArrayList<DiemDanh> list;
    DanhSachDAO danhSachDAO;
    DanhSachAdapter adapter;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_diemdanh,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ryc = view.findViewById(R.id.ryc);
        btnAdd = view.findViewById(R.id.btnAdd);
        danhSachDAO = new DanhSachDAO(getContext());
        list = danhSachDAO.getList();
        adapter = new DanhSachAdapter(getContext(),list,danhSachDAO);
        ryc.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DiemDanh diemDanh = new DiemDanh();
                DialogThem(diemDanh);
            }
        });
    }

    public void DialogThem(DiemDanh diemDanh){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View v = ((Activity)getContext()).getLayoutInflater().inflate(R.layout.dialogthem,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText edtMa = v.findViewById(R.id.edtMa);
        EditText edtTen = v.findViewById(R.id.edtTen);
        EditText edtBuoi = v.findViewById(R.id.edtBuoi);
        Button btnThem = v.findViewById(R.id.btnThem);

        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ma = edtMa.getText().toString();
                String ten = edtTen.getText().toString();
                String buoi = edtBuoi.getText().toString();


                diemDanh.setMasv(ma);
                diemDanh.setHoTen(ten);
                diemDanh.setTongVang(Integer.parseInt(buoi));

                int check = danhSachDAO.addRow(diemDanh);
                if (check > 0){
                    Toast.makeText(getContext(), "Them thanh cong !!!", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(danhSachDAO.getList());
                    adapter.notifyDataSetChanged();
                    dialog.dismiss();
                }
                else {
                    Toast.makeText(getContext(), "Them that bai !!", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}
