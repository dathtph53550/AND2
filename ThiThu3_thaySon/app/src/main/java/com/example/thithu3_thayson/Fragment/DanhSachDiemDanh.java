package com.example.thithu3_thayson.Fragment;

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

import com.example.thithu3_thayson.Adapter.DiemDanhAdapter;
import com.example.thithu3_thayson.DAO.DiemDanhDAO;
import com.example.thithu3_thayson.DTO.DiemDanh;
import com.example.thithu3_thayson.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class DanhSachDiemDanh extends Fragment {

    RecyclerView ryc;
    FloatingActionButton btnAdd;
    ArrayList<DiemDanh> list;
    DiemDanhDAO diemDanhDAO;
    DiemDanhAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_danhsachdiemdanh,container,false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ryc = view.findViewById(R.id.ryc);
        btnAdd = view.findViewById(R.id.btnThem);
        diemDanhDAO = new DiemDanhDAO(getContext());
        list = diemDanhDAO.getList();
        adapter = new DiemDanhAdapter(getContext(),list,diemDanhDAO);
        ryc.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DiemDanh dd = new DiemDanh();
                DialogThem(dd);
            }
        });
    }

    public void DialogThem(DiemDanh dd){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View v = ((Activity)getContext()).getLayoutInflater().inflate(R.layout.dialog_them,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText edtMaSv = v.findViewById(R.id.edtMaSv);
        EditText edtTenSV = v.findViewById(R.id.edtTenSV);
        EditText edtBuoiVang = v.findViewById(R.id.edtBuoiVang);
        Button btnAdd = v.findViewById(R.id.btnAdd);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ma = edtMaSv.getText().toString();
                String ten = edtTenSV.getText().toString();
                String buoiVang = edtBuoiVang.getText().toString();

                dd.setMa(ma);
                dd.setHoTen(ten);
                dd.setTong_Vang(Integer.parseInt(buoiVang));
                int check = diemDanhDAO.addRow(dd);
                if(check > 0){
                    Toast.makeText(getContext(), "Them thanh cong", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(diemDanhDAO.getList());
                    adapter.notifyDataSetChanged();
                    dialog.dismiss();
                }
                else {
                    Toast.makeText(getContext(), "Them khong thanh cong", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

}
