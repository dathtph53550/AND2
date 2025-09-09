package com.example.duanmau.mahinhnav;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.duanmau.Adapter.PhieuMuonAdapter;
import com.example.duanmau.DAO.PhieuMuonDAO;
import com.example.duanmau.DAO.SachDAO;
import com.example.duanmau.DAO.ThanhVienDAO;
import com.example.duanmau.DTO.PhieuMuonDTO;
import com.example.duanmau.DTO.SachDTO;
import com.example.duanmau.DTO.ThanhVienDTO;
import com.example.duanmau.R;
import com.example.duanmau.SpinnerDA.SpinnerSach;
import com.example.duanmau.SpinnerDA.SpinnerThanhVien;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class QuanLyPhieuMuon extends Fragment {
    FloatingActionButton btn_add_moi_phieumuon;
    ListView lvpm;
    PhieuMuonDAO phieuMuonDAO;

    SpinnerSach spinnerSach;
    SpinnerThanhVien spinnerThanhVien;
    ArrayList<PhieuMuonDTO> listPhieuMuon;
    ArrayList<SachDTO> listSachDTO;
    ArrayList<ThanhVienDTO> listThanhVienDTO;
    SachDAO sachDAO;
    ThanhVienDAO thanhVienDAO;
    int masach, mathanhvien;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.quanlyphieumuon, container, false);
        lvpm = v.findViewById(R.id.lv_qlphieumuon);
        btn_add_moi_phieumuon = v.findViewById(R.id.btn_add_phieumuon_aa);
        phieuMuonDAO = new PhieuMuonDAO(getContext());
        capnhatphieumuon();
        return v;
    }

    public void capnhatphieumuon() {
        listPhieuMuon = (ArrayList<PhieuMuonDTO>) phieuMuonDAO.getAllPhieuMuon();
        PhieuMuonAdapter phieuMuonAdapter = new PhieuMuonAdapter(getActivity(), listPhieuMuon);
        lvpm.setAdapter(phieuMuonAdapter);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        btn_add_moi_phieumuon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                View view1 = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_phieumuon, null);
                builder.setView(view1);
                AlertDialog alertDialog = builder.create();
                alertDialog.show();

                Spinner sp_Sach = view1.findViewById(R.id.spinnersach);
                EditText edt_maphieumuon = view1.findViewById(R.id.edt_maphieumuon);
                EditText edt_ngaymuon = view1.findViewById(R.id.ed_ngaymuon);
                EditText edt_giamuon = view1.findViewById(R.id.ed_giamuon);
                Spinner sp_ThanhVien = view1.findViewById(R.id.spinnertv);
                CheckBox chk_sachtra = view1.findViewById(R.id.chk_sachtra);
                Button btn_save = view1.findViewById(R.id.btn_luu_phieumuon);

                listSachDTO = new ArrayList<>();
                listThanhVienDTO = new ArrayList<>();
                sachDAO = new SachDAO(getContext());
                thanhVienDAO = new ThanhVienDAO(getContext());

                listSachDTO = (ArrayList<SachDTO>) sachDAO.getAllSach();
                listThanhVienDTO = (ArrayList<ThanhVienDTO>) thanhVienDAO.getAll();

                spinnerSach = new SpinnerSach(getContext(), listSachDTO);
                spinnerThanhVien = new SpinnerThanhVien(getContext(), listThanhVienDTO);

                sp_Sach.setAdapter(spinnerSach);
                sp_ThanhVien.setAdapter(spinnerThanhVien);

                sp_Sach.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        masach = listSachDTO.get(position).getMaSach();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

                sp_ThanhVien.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        mathanhvien = listThanhVienDTO.get(position).getMaThanhVien();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

                btn_save.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String maPhieuMuon = edt_maphieumuon.getText().toString();
                        String ngayMuon = edt_ngaymuon.getText().toString();
                        String giaMuon = edt_giamuon.getText().toString();
                        boolean daTraSach = chk_sachtra.isChecked();
                        String trangthai = "";
                        if (daTraSach == true) {
                            trangthai = "Đã Trả Sách";
                        } else {
                            trangthai = "Chưa Trả Sách";


                        }

                        if (ngayMuon.isEmpty() || giaMuon.isEmpty()) {
                            Toast.makeText(getContext(), "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                        } else {
                            PhieuMuonDTO phieuMuonDTO = new PhieuMuonDTO();
                            phieuMuonDTO.setMaPhieuMuon(maPhieuMuon);
                            phieuMuonDTO.setMaSach(masach);
                            phieuMuonDTO.setMaThanhVien(mathanhvien);
                            phieuMuonDTO.setNgayThue(ngayMuon);
                            phieuMuonDTO.setTienThue(Integer.parseInt(giaMuon));
                            phieuMuonDTO.setTraSach(trangthai+"");

                            long result = phieuMuonDAO.AddRowPhieuMuon(phieuMuonDTO);
                            if (result > 0) {
                                Toast.makeText(getContext(), "Thêm phiếu mượn thành công", Toast.LENGTH_SHORT).show();
                                capnhatphieumuon();
                                alertDialog.dismiss();
                            } else {
                                Toast.makeText(getContext(), "Thêm phiếu mượn thất bại", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                });
            }
        });
    }
}
