package com.example.duanmau.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.duanmau.DAO.PhieuMuonDAO;
import com.example.duanmau.DAO.SachDAO;
import com.example.duanmau.DAO.ThanhVienDAO;
import com.example.duanmau.DTO.PhieuMuonDTO;
import com.example.duanmau.DTO.SachDTO;
import com.example.duanmau.DTO.ThanhVienDTO;
import com.example.duanmau.R;
import com.example.duanmau.SpinnerDA.SpinnerSach;
import com.example.duanmau.SpinnerDA.SpinnerThanhVien;
import com.example.duanmau.mahinhnav.QuanLyPhieuMuon;

import java.util.ArrayList;

public class    PhieuMuonAdapter extends ArrayAdapter<PhieuMuonDTO> {
    private Context context;
    private ArrayList<PhieuMuonDTO> listPhieuMuon;
    ImageButton btn_deletephieumuon;
    private QuanLyPhieuMuon fragmentpm;
    ArrayList<SachDTO> listsach;
    ArrayList<ThanhVienDTO> listthanhvien;
    SachDTO sachDTO;
    ThanhVienDTO thanhVienDTO;
    SachDAO sachDAO;
    ThanhVienDAO thanhVienDAO;
    int masach, mathanhvien,masachmoi,mathanhvienmoi;
    SpinnerSach spinnerSach;
    SpinnerThanhVien spinnerThanhVien;
    String TAG = "zzzzzzz";

    public PhieuMuonAdapter(Context context, ArrayList<PhieuMuonDTO> listPhieuMuon) {
        super(context, 0, listPhieuMuon);
        this.context = context;
        this.listPhieuMuon = listPhieuMuon;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            v = View.inflate(context, R.layout.item_phieumuon, null);
        }
        PhieuMuonDTO item = listPhieuMuon.get(position);
        if (item != null) {
            SachDAO sachDAO = new SachDAO(context);
            ThanhVienDAO thanhVienDAO = new ThanhVienDAO(context);
            SachDTO sachDTO = sachDAO.getID(String.valueOf(item.getMaSach()));
            ThanhVienDTO thanhVienDTO = thanhVienDAO.getID(String.valueOf(item.getMaThanhVien()));
            TextView txt_maphieumuon = v.findViewById(R.id.txt_maphieu);
            TextView txt_thanhvien = v.findViewById(R.id.txt_thanhvien_pm);
            TextView txt_tensach = v.findViewById(R.id.txt_tensach_pm);
            TextView txt_tienthue = v.findViewById(R.id.txt_tienthue_pm);
            TextView txt_trasach = v.findViewById(R.id.txttrasach);
            TextView txt_ngaythue = v.findViewById(R.id.txtngaythue);
            btn_deletephieumuon = v.findViewById(R.id.btn_deletepm);

            txt_maphieumuon.setText("Mã phiếu : " + item.getMaPhieuMuon());
            txt_thanhvien.setText("Thành viên : " + thanhVienDTO.getTenThanhvien());
            txt_tensach.setText("Tên sách : " + sachDTO.getTenSach());
            txt_tienthue.setText("Tiền thuê : " + item.getTienThue());
            // doi mau chu
            String trangthai = item.getTraSach();
            if (trangthai.equals("Đã Trả Sách")) {
                txt_trasach.setTextColor(context.getResources().getColor(R.color.black));
            } else if (trangthai.equals("Chưa Trả Sách")) {
                txt_trasach.setTextColor(context.getResources().getColor(R.color.red));
            }
            txt_trasach.setText(" " + trangthai);
            txt_ngaythue.setText("Ngày thuê : " + item.getNgayThue());


        }
        btn_deletephieumuon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(v.getContext());
                builder.setTitle("Delete");
                builder.setMessage("Bạn có muốn xóa phiếu mượn không?");
                builder.setPositiveButton("Yes", (dialog, which) -> {
                    PhieuMuonDAO phieuMuonDAO = new PhieuMuonDAO(context);
                    phieuMuonDAO.DeleteRow(item.getMaPhieuMuon());
                    listPhieuMuon.remove(position);
                    notifyDataSetChanged();
                });
                builder.setNegativeButton("No", (dialog, which) -> {
                    dialog.dismiss();
                });
                AlertDialog alertDialog = builder.create();
                alertDialog.show();
            }
        });

        v.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                showUpdateDialogPhieuMuon(item, position);
                return true;
                }
            });


        return v;

    }

    private void showUpdateDialogPhieuMuon(PhieuMuonDTO item, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View dialogView = View.inflate(context, R.layout.dialog_up_phieumuon, null);
        builder.setView(dialogView);
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
        // ánh x view
        EditText edt_up_maphieumuon = dialogView.findViewById(R.id.edt_up_maphieumuon);
        EditText edt_up_ngaymuon = dialogView.findViewById(R.id.ed_ngaymuon_up);
        EditText edt_up_giamuon = dialogView.findViewById(R.id.ed_giamuon_up);
        Spinner sp_up_thanhvien = dialogView.findViewById(R.id.spinnertv_up);
        Spinner sp_up_sach = dialogView.findViewById(R.id.spinnersach_up);
        CheckBox chk_sachtra = dialogView.findViewById(R.id.chk_sachtra_up);
        Button btn_up_phieumuon = dialogView.findViewById(R.id.btn_up_phieumuon);

        // hien len spinner

        listsach = new ArrayList<>();
        sachDAO = new SachDAO(getContext());
        listsach = (ArrayList<SachDTO>) sachDAO.getAllSach();
        spinnerSach = new SpinnerSach(getContext(), listsach);
        sp_up_sach.setAdapter(spinnerSach);

        listthanhvien = new ArrayList<>();
        thanhVienDAO = new ThanhVienDAO(getContext());
        listthanhvien = (ArrayList<ThanhVienDTO>) thanhVienDAO.getAll();
        spinnerThanhVien = new SpinnerThanhVien(getContext(), listthanhvien);
        sp_up_thanhvien.setAdapter(spinnerThanhVien);

        sp_up_sach.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                masach = listsach.get(position).getMaSach();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        sp_up_thanhvien.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                mathanhvien = listthanhvien.get(position).getMaThanhVien();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        for (int i = 0; i < listsach.size(); i++) {
            Log.d(TAG," " + listsach.get(i).getMaSach()+" || " + item.getMaSach() + "");
            if (listsach.get(i).getMaSach() == item.getMaSach()) {
                Log.d(TAG, "showUpdateDialogPhieuMuon: " + listsach.get(i).getMaSach());
                sp_up_sach.setSelection(i);
                break;
            }
        }

        for (int i = 0; i < listthanhvien.size(); i++) {
            if (listthanhvien.get(i).getMaThanhVien() == item.getMaThanhVien()) {
                sp_up_thanhvien.setSelection(i);
                break;
            }
        }

        chk_sachtra.setChecked(item.getTraSach().equals("Đã Trả Sách"));

        edt_up_maphieumuon.setText(String.valueOf(item.getMaPhieuMuon()));
        edt_up_ngaymuon.setText(item.getNgayThue());
        edt_up_giamuon.setText(String.valueOf(item.getTienThue()));

        btn_up_phieumuon.setOnClickListener(v -> {
            String ngayThue = edt_up_ngaymuon.getText().toString();
            String tienThueStr = edt_up_giamuon.getText().toString();
            boolean traSach = chk_sachtra.isChecked();

            if (ngayThue.isEmpty() || tienThueStr.isEmpty()) {
                // handle error
                return;
            }

            int tienThue = Integer.parseInt(tienThueStr);

            item.setNgayThue(ngayThue);
            item.setTienThue(tienThue);
            item.setMaSach(masach);
            item.setMaThanhVien(mathanhvien);
            item.setTraSach(traSach ? "Đã Trả Sách" : "Chưa Trả Sách");

            PhieuMuonDAO phieuMuonDAO = new PhieuMuonDAO(context);
            phieuMuonDAO.UpdateRow(item);

            listPhieuMuon.set(position, item);
            notifyDataSetChanged();
            alertDialog.dismiss();
        });









    }
}
