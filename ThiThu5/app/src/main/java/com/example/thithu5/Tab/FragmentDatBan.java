package com.example.thithu5.Tab;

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

import com.example.thithu5.Adapter.DatBanAdapter;
import com.example.thithu5.DAO.DatBanDAO;
import com.example.thithu5.DTO.DatBan;
import com.example.thithu5.R;

import java.util.ArrayList;

public class FragmentDatBan extends Fragment {
    RecyclerView ryc;
    Button btnThem;
    DatBanDAO datBanDAO;
    ArrayList<DatBan> list;
    DatBanAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_datban, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ryc = view.findViewById(R.id.ryc);
        btnThem = view.findViewById(R.id.btnThem);
        datBanDAO = new DatBanDAO(getContext());
        list = datBanDAO.getList();
        adapter = new DatBanAdapter(getContext(), list, datBanDAO);
        ryc.setAdapter(adapter);

        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatBan datBan = new DatBan();
                DialogThemDatBan(datBan);
            }
        });
    }

    public void DialogThemDatBan(DatBan datBan){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View v = ((Activity)getContext()).getLayoutInflater().inflate(R.layout.dialog_them,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();


        //anh xa
        EditText edtSoBan =v.findViewById(R.id.edtSoBan);
        EditText edtThoiGian =v.findViewById(R.id.edtThoiGian);
        EditText edtGhiChu =v.findViewById(R.id.edtGhiChu);
        Button btnThem = v.findViewById(R.id.btnThem);

        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String soBan = edtSoBan.getText().toString();
                String thoiGian = edtThoiGian.getText().toString();
                String ghiChu = edtGhiChu.getText().toString();

                datBan.setSoBan(Integer.parseInt(soBan));
                datBan.setThoiGian(thoiGian);
                datBan.setGhiChu(ghiChu);

                int check = datBanDAO.addRow(datBan);
                if(check > 0){
                    Toast.makeText(getContext(), "Dat Ban Thanh Cong !!", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(datBanDAO.getList());
                    adapter.notifyDataSetChanged();
                    dialog.dismiss();
                }
                else{
                    Toast.makeText(getContext(), "Dat Ban That Bai !!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
