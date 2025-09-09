package com.example.duanmau.Adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.duanmau.DAO.ThanhVienDAO;
import com.example.duanmau.DTO.ThanhVienDTO;
import com.example.duanmau.R;

import java.util.ArrayList;

public class ThanhVienAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<ThanhVienDTO> listtv;

    public ThanhVienAdapter(Context context, ArrayList<ThanhVienDTO> listtv) {
        this.context = context;
        this.listtv = listtv;
    }

    @Override
    public int getCount() {
        return listtv.size();
    }

    @Override
    public Object getItem(int position) {
        return listtv.get(position);
    }

    @Override
    public long getItemId(int position) {
        return listtv.get(position).getMaThanhVien();
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        View row;
        if (convertView != null) {
            row = convertView;
        } else {
            row = View.inflate(context, R.layout.item_thanhvien, null);
        }

        final ThanhVienDTO thanhVienDTO = listtv.get(position);
        TextView txt_matv = row.findViewById(R.id.txt_matv);
        TextView txt_tentv = row.findViewById(R.id.txt_tentv);
        TextView txt_namsinh = row.findViewById(R.id.txt_namsinhtv);
        ImageButton btn_deletetv = row.findViewById(R.id.btn_deletetv);

        txt_matv.setText("Mã thành viên : " + thanhVienDTO.getMaThanhVien());
        txt_tentv.setText("Tên thành viên : " + thanhVienDTO.getTenThanhvien());
        txt_namsinh.setText("Năm sinh : " + thanhVienDTO.getNamSinh());

        btn_deletetv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ThanhVienDAO thanhVienDAO = new ThanhVienDAO(context);
                thanhVienDAO.DeleteRow(thanhVienDTO.getMaThanhVien());
                listtv.remove(position);
                notifyDataSetChanged();
            }
        });

        row.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                showUpdateDialog(thanhVienDTO, position);
                return true;
            }
        });

        return row;
    }

    private void showUpdateDialog(final ThanhVienDTO thanhVienDTO, final int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View dialogView = LayoutInflater.from(context).inflate(R.layout.item_update_thanhvien, null);
        builder.setView(dialogView);
        AlertDialog alertDialog = builder.create();
        alertDialog.show();

        EditText edt_mathanhvien_up = dialogView.findViewById(R.id.edt_mathanhvien_up);
        EditText edt_tenthanhvien_up = dialogView.findViewById(R.id.edt_tenthanhvien_up);
        EditText edt_namsinhthanhvien_up = dialogView.findViewById(R.id.edt_namsinhthanhvien_up);
        Button btn_huy_up = dialogView.findViewById(R.id.btn_huy_up);
        Button btn_luu_up = dialogView.findViewById(R.id.btn_luu_up);

        edt_mathanhvien_up.setText(String.valueOf(thanhVienDTO.getMaThanhVien()));
        edt_tenthanhvien_up.setText(thanhVienDTO.getTenThanhvien());
        edt_namsinhthanhvien_up.setText(String.valueOf(thanhVienDTO.getNamSinh()));

        btn_huy_up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alertDialog.dismiss();
            }
        });

        btn_luu_up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String matv = edt_mathanhvien_up.getText().toString();
                String tentv = edt_tenthanhvien_up.getText().toString();
                String namsinh = edt_namsinhthanhvien_up.getText().toString();

                if (TextUtils.isEmpty(matv) | TextUtils.isEmpty(tentv) | TextUtils.isEmpty(namsinh)) {
                    Toast.makeText(context, "Không ddc bo trong", Toast.LENGTH_SHORT).show();
                    return;
                }

                thanhVienDTO.setMaThanhVien(Integer.parseInt(matv));
                thanhVienDTO.setTenThanhvien(tentv);
                thanhVienDTO.setNamSinh(Integer.parseInt(namsinh));

                ThanhVienDAO thanhVienDAO = new ThanhVienDAO(context);
                thanhVienDAO.UpdateRow(thanhVienDTO);
                listtv.set(position, thanhVienDTO);
                notifyDataSetChanged();
                alertDialog.dismiss();
            }
        });
    }
}
