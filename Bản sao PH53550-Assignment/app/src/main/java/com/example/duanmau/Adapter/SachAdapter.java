package com.example.duanmau.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.duanmau.DAO.LoaiSachDAO;
import com.example.duanmau.DAO.SachDAO;
import com.example.duanmau.DTO.LoaiSachDTO;
import com.example.duanmau.DTO.SachDTO;
import com.example.duanmau.R;
import com.example.duanmau.SpinnerDA.SpinnerLoaiSach;
import com.example.duanmau.mahinhnav.QuanLySach;

import java.util.ArrayList;
import java.util.List;

public class SachAdapter extends ArrayAdapter<SachDTO> {
    private Context context;
    QuanLySach fragment;
    List<SachDTO> listsach ;
    TextView tvMaSach, tvTensach, tvGiaThue, tvLoai;
    ImageButton btnDeleteSach;
    SpinnerLoaiSach spinnerLoaiSach;
    ArrayList<LoaiSachDTO> listLoaiSach;
    LoaiSachDTO loaiSachDTO;
    LoaiSachDAO loaiSachDAO;
    int maloaisach, maloaisachmoi;

    public SachAdapter(@NonNull Context context, List<SachDTO> listsach, QuanLySach fragment) {
        super(context, 0, listsach);
        this.context = context;
        this.listsach = listsach;
        this.fragment = fragment;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            v = inflater.inflate(R.layout.item_row_sach, null);
        }
        final SachDTO item = listsach.get(position);
        if (item != null) {
            LoaiSachDAO loaiSachDAO = new LoaiSachDAO(context);
            LoaiSachDTO loaiSachDTO = loaiSachDAO.getID(String.valueOf(item.getMaLoaiSach()));
            tvMaSach = v.findViewById(R.id.txt_masach);
            tvTensach = v.findViewById(R.id.txt_tensachmoi);
            tvGiaThue = v.findViewById(R.id.txt_tienthuesach);
            tvLoai = v.findViewById(R.id.txt_tenloaisach_sach);
            btnDeleteSach = v.findViewById(R.id.btn_deletesach);

            tvMaSach.setText("Mã sách: " + item.getMaSach());
            tvTensach.setText("Tên sách: " + item.getTenSach());
            tvGiaThue.setText("Giá thuê: " + item.getGiaThue());
            tvLoai.setText("Loại sách: " + loaiSachDTO.getTenLoaiSach());
        }
        btnDeleteSach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(v.getContext());
                builder.setTitle("Delete");
                builder.setMessage("Bạn có muốn xóa sách không?");
                builder.setPositiveButton("Yes", (dialog, which) -> {
                    SachDAO sachDAO = new SachDAO(context);
                    sachDAO.DeleteRowSach(item.getMaSach());
                    listsach.remove(position);
                    notifyDataSetChanged();
                    fragment.capnhatsach();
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
                showUpdateDialogSach(item, position);
                return true;
            }
        });

        return v;
    }

    private void showUpdateDialogSach(SachDTO item, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View dialogView = LayoutInflater.from(context).inflate(R.layout.dialong_up_sach, null);
        builder.setView(dialogView);
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
        EditText edt_up_masach = dialogView.findViewById(R.id.edt_up_masach);
        EditText edt_up_tensach = dialogView.findViewById(R.id.edt_up_tensach);
        EditText edt_up_giathue = dialogView.findViewById(R.id.edt_up_giathue);
        Spinner spn_up_theloai = dialogView.findViewById(R.id.spn_up_theloai);
        Button btn_up_sach = dialogView.findViewById(R.id.btn_up_sach);
        listLoaiSach = new ArrayList<>();
        loaiSachDAO = new LoaiSachDAO(getContext());
        listLoaiSach = (ArrayList<LoaiSachDTO>) loaiSachDAO.getAllLoaiSach();
        spinnerLoaiSach = new SpinnerLoaiSach(getContext(), listLoaiSach);
        spn_up_theloai.setAdapter(spinnerLoaiSach);
        spn_up_theloai.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                maloaisach = listLoaiSach.get(position).getMaLoaiSach();
                Toast.makeText(getContext(), "Chọn " + listLoaiSach.get(position).getTenLoaiSach(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Đặt vị trí mặc định của Spinner là loại sách hiện tại của cuốn sách đang cập nhật
        for (int i = 0; i < listLoaiSach.size(); i++) {
            if (listLoaiSach.get(i).getMaLoaiSach() == item.getMaLoaiSach()) {
                spn_up_theloai.setSelection(i);
                break;
            }
        }

        edt_up_masach.setText(String.valueOf(item.getMaSach()));
        edt_up_tensach.setText(item.getTenSach());
        edt_up_giathue.setText(String.valueOf(item.getGiaThue()));

        btn_up_sach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int maSach = Integer.parseInt(edt_up_masach.getText().toString());
                String tenSach = edt_up_tensach.getText().toString();
                int giaThue = Integer.parseInt(edt_up_giathue.getText().toString());

                item.setMaSach(maSach);
                item.setTenSach(tenSach);
                item.setGiaThue(giaThue);
                item.setMaLoaiSach(maloaisach);

                SachDAO sachDAO = new SachDAO(context);
                int isUpdated = sachDAO.UpdateSach(item);

                if (isUpdated > 0) {
                    listsach.set(position, item);
                    notifyDataSetChanged();
                    Toast.makeText(context, "Cập nhật sách thành công!", Toast.LENGTH_SHORT).show();
                    fragment.capnhatsach();
                    alertDialog.dismiss();
                } else {
                    Toast.makeText(context, "Cập nhật sách thất bại!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
