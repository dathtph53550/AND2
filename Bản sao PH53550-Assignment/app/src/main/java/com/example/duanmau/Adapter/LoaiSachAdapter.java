package com.example.duanmau.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import com.example.duanmau.DAO.LoaiSachDAO;
import com.example.duanmau.DTO.LoaiSachDTO;
import com.example.duanmau.R;

import java.util.List;

public class LoaiSachAdapter extends BaseAdapter {

    private Context context;
    List<LoaiSachDTO> listLoaiSach;

    public LoaiSachAdapter(Context context, List<LoaiSachDTO> listLoaiSach) {
        this.context = context;
        this.listLoaiSach = listLoaiSach;
    }

    @Override
    public int getCount() {
        return listLoaiSach.size();
    }

    @Override
    public Object getItem(int position) {
        return listLoaiSach.get(position);
    }

    @Override
    public long getItemId(int position) {
        return listLoaiSach.get(position).getMaLoaiSach();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row;
        if (convertView != null) {
            row = convertView;
        } else {
            row = View.inflate(context, R.layout.item_loaach, null);
        }
        LoaiSachDTO loaiSachDTO = listLoaiSach.get(position);
        TextView txt_maloaisach = row.findViewById(R.id.txt_maloaisach);
        TextView txt_tenloaisach = row.findViewById(R.id.txt_tenloaisach);
        ImageButton btn_deleteloaisach = row.findViewById(R.id.btn_deleteloaisach);
        txt_maloaisach.setText("Mã loại sách : " + loaiSachDTO.getMaLoaiSach());
        txt_tenloaisach.setText("Tên loại sách : " + loaiSachDTO.getTenLoaiSach());
        btn_deleteloaisach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoaiSachDAO loaiSachDAO = new LoaiSachDAO(context);
                loaiSachDAO.DeleteRow(loaiSachDTO.getMaLoaiSach());
                listLoaiSach.remove(position);
                notifyDataSetChanged();
            }
        });
        row.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                showUpdateDialog(loaiSachDTO, position);
                return true;
            }

            private void showUpdateDialog(LoaiSachDTO loaiSachDTO, int position) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_loaisach, null);
                builder.setView(dialogView);
                AlertDialog alertDialog = builder.create();
                alertDialog.show();
                EditText edt_maloaisach = dialogView.findViewById(R.id.edt_maloaisach);
                EditText edt_tenloaisach = dialogView.findViewById(R.id.edt_tenloaisach);
                Button btn_huy_loaisach = dialogView.findViewById(R.id.btn_huy_loaisach);
                Button btn_luu_loaisach = dialogView.findViewById(R.id.btn_luu_loaisach);
                edt_maloaisach.setText(String.valueOf(loaiSachDTO.getMaLoaiSach()));
                edt_tenloaisach.setText(loaiSachDTO.getTenLoaiSach());
                btn_luu_loaisach.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String maloaisach =        edt_maloaisach.getText().toString();
                        String tenloaisach = edt_tenloaisach.getText().toString();
                        loaiSachDTO.setMaLoaiSach(Integer.parseInt(maloaisach));
                        loaiSachDTO.setTenLoaiSach(tenloaisach);
                        LoaiSachDAO loaiSachDAO = new LoaiSachDAO(context);
                        loaiSachDAO.Upddate(loaiSachDTO);
                        listLoaiSach.set(position, loaiSachDTO);
                        notifyDataSetChanged();
                        alertDialog.dismiss();
                    }
                });
            }
        });


        return row;
    }
}
