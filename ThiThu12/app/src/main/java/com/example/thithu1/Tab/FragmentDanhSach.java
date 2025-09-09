package com.example.thithu1.Tab;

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

import com.example.thithu1.Adapter.DanhSachAdapter;
import com.example.thithu1.DAO.DanhSachDAO;
import com.example.thithu1.DTO.DanhSach;
import com.example.thithu1.R;

import java.util.ArrayList;

public class FragmentDanhSach extends Fragment {

    ArrayList<DanhSach> list;
    Button btnThem;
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
                DialogThemBietOn(ds);
            }
        });
    }

    public void DialogThemBietOn(DanhSach ds){
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        LayoutInflater inflater = ((Activity)getContext()).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialogthemdanhsach,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();
        dialog.show();

        //anh xa
        EditText tvNgayThi = v.findViewById(R.id.edtNgayThi);
        EditText tvCaThi = v.findViewById(R.id.edtCaThi);
        EditText tvPhongThi = v.findViewById(R.id.edtPhongThi);
        EditText tvTenMon = v.findViewById(R.id.edtTenMon);
        Button btnThemdia = v.findViewById(R.id.btnThem);
        Button btnCacle = v.findViewById(R.id.btnCancle);


        btnThemdia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ngay = tvNgayThi.getText().toString();
                int ca = Integer.parseInt(tvCaThi.getText().toString());
                String phongThi = tvPhongThi.getText().toString();
                String tenMon = tvTenMon.getText().toString();

                if(ca < 1 || ca > 6){
                    Toast.makeText(getContext(), "Vui long nhap ca tu 1 - 6", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(phongThi.length() != 3){
                    Toast.makeText(getContext(), "Vui long nhap phong co 3 ky tu", Toast.LENGTH_SHORT).show();
                    return;
                }
                ds.setNgayThi(ngay);
                ds.setId(ds.getId());
                ds.setCaThi(ca);
                ds.setPhongThi(phongThi);
                ds.setTenMon(tenMon);

                int res = danhSachDAO.AddRow(ds);
                if(res > 0){
                    list.add(ds); // Thêm mục mới vào danh sách
                    ryc.post(new Runnable() {
                        @Override
                        public void run() {
                            list.clear();
                            list.addAll(danhSachDAO.getList());
                            adapter.notifyItemInserted(list.size() - 1); // Cập nhật mục mới vào RecyclerView
                            ryc.scrollToPosition(list.size() - 1); // Cuộn đến mục mới
                            Log.d("zzzzz", "Item được thêm ở vị trí : " + (list.size() - 1));
                        }
                    });

                    Toast.makeText(getContext(), "Them thanh cong", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                }

            }
        });

        btnCacle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
    }
}
