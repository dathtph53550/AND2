package com.example.duanmau.mahinhnav;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.duanmau.Adapter.SachAdapter;
import com.example.duanmau.DAO.LoaiSachDAO;
import com.example.duanmau.DAO.SachDAO;
import com.example.duanmau.DTO.LoaiSachDTO;
import com.example.duanmau.DTO.SachDTO;
import com.example.duanmau.R;
import com.example.duanmau.SpinnerDA.SpinnerLoaiSach;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class QuanLySach extends Fragment {
    FloatingActionButton btn_add_moi_sach;
    ListView lv;
    ArrayList<SachDTO> listSach;
    EditText edtMaSach, edtTenSach, edtGiaThue;
    Spinner spinner;
    Button btnLuusach;
    SachDAO sachDAO;
    SachAdapter sachAdapter;
    SpinnerLoaiSach spinnerLoaiSach;
    ArrayList<LoaiSachDTO> listLoaiSach;
    LoaiSachDTO loaiSachDTO;
    LoaiSachDAO loaiSachDAO;
    int maloaisach;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.quanlisach, container, false);
        lv = v.findViewById(R.id.lv_qlsach);
        btn_add_moi_sach = v.findViewById(R.id.btn_add_sach_aa);
        sachDAO = new SachDAO(getContext());
        capnhatsach();
        return v;
    }

    public void capnhatsach() {
        listSach = (ArrayList<SachDTO>) sachDAO.getAllSach();
        sachAdapter = new SachAdapter(getActivity(), listSach, this);
        lv.setAdapter(sachAdapter);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        btn_add_moi_sach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                View view1 = LayoutInflater.from(getContext()).inflate(R.layout.dialong_add_sach, null);
                builder.setView(view1);
                AlertDialog alertDialog = builder.create();
                alertDialog.show();

                EditText edt_add_masach = view1.findViewById(R.id.edt_add_masach);
                EditText edt_add_tensach = view1.findViewById(R.id.edt_add_tensach);
                EditText edt_add_giathue = view1.findViewById(R.id.edt_add_giathue);
                Spinner spn_theloai = view1.findViewById(R.id.spn_theloai);
                Button btn_luu_sach = view1.findViewById(R.id.btn_luu_sach);

                listLoaiSach = new ArrayList<>();
                loaiSachDAO = new LoaiSachDAO(getContext());
                listLoaiSach = (ArrayList<LoaiSachDTO>) loaiSachDAO.getAllLoaiSach();
                spinnerLoaiSach = new SpinnerLoaiSach(getContext(), listLoaiSach);
                spn_theloai.setAdapter(spinnerLoaiSach);
                spn_theloai.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        maloaisach = listLoaiSach.get(position).getMaLoaiSach();
                        Toast.makeText(getContext(), "Chọn " + listLoaiSach.get(position).getTenLoaiSach(), Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

                btn_luu_sach.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String maSach = edt_add_masach.getText().toString();
                        String tenSach = edt_add_tensach.getText().toString();
                        String giaThue = edt_add_giathue.getText().toString();

                        if (maSach.isEmpty() || tenSach.isEmpty() || giaThue.isEmpty()) {
                            Toast.makeText(getContext(), "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                        } else {
                            SachDTO sachDTO = new SachDTO();
                            sachDTO.setMaSach(Integer.parseInt(maSach));
                            sachDTO.setTenSach(tenSach);
                            sachDTO.setGiaThue(Integer.parseInt(giaThue));
                            sachDTO.setMaLoaiSach(maloaisach);

                            long result = sachDAO.AddRowSach(sachDTO);
                            if (result > 0) {
                                Toast.makeText(getContext(), "Thêm sách thành công", Toast.LENGTH_SHORT).show();
                                capnhatsach();
                                alertDialog.dismiss();
                            } else {
                                Toast.makeText(getContext(), "Thêm sách thất bại", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                });
            }
        });
    }
}
