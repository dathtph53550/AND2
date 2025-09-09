package com.example.nes24_final.Adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nes24_final.DAO.CongViecDAO;
import com.example.nes24_final.DTO.CongViec;
import com.example.nes24_final.R;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AdapterCongViec extends RecyclerView.Adapter<AdapterCongViec.CongViecHolder> {

    Context context;
    ArrayList<CongViec> list;
    public final CongViecDAO congViecDAO;

    public AdapterCongViec(Context context, ArrayList<CongViec> list, CongViecDAO congViecDAO) {
        this.context = context;
        this.list = list;
        this.congViecDAO = congViecDAO;
    }

    @NonNull
    @Override
    public CongViecHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_congviec,parent,false);
        return new CongViecHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CongViecHolder holder, int position) {
        CongViec cv = list.get(position);
        holder.tvNgayThang.setText(cv.getNgayThang());
        holder.tvTenCongViec.setText(cv.getTenCongViec());

        holder.imgDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Cảnh Báo");
                builder.setIcon(R.drawable.warning);
                builder.setMessage("Bạn có chắc chắn muốn xoá công việc này không ?");
                builder.setCancelable(false);

                builder.setPositiveButton("Có ", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int id = list.get(holder.getAdapterPosition()).getId();
                        boolean check = congViecDAO.deleteCongViec(id);
                        if(check){
                            Toast.makeText(context, "Xoa Thanh cong", Toast.LENGTH_SHORT).show();
//                            list.clear();
//                            list = toDoDao.getList();
//                            notifyDataSetChanged();
                            list.clear();
                            list.addAll(congViecDAO.getListMail(cv.getEmail()));
                            notifyItemRemoved(holder.getAdapterPosition());
                        }
                        else{
                            Toast.makeText(context, "Xoa That Bai", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                builder.setNegativeButton("Không", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                AlertDialog alertDialog = builder.create();
                alertDialog.show();

            }
        });

        holder.chkTrangThai.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                int id = list.get(holder.getAdapterPosition()).getId();
                boolean check_result = congViecDAO.updateStatus(id,holder.chkTrangThai.isChecked());
                if (check_result){
                    Toast.makeText(context, "Đã update thành công !!", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(congViecDAO.getListMail(cv.getEmail()));
                    notifyDataSetChanged();
                }
                else {
                    Toast.makeText(context, "Update Thất Bại !!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        holder.imgUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CongViec cv = list.get(holder.getAdapterPosition());
                DialogUpdate(cv);
            }
        });

    }

    public void DialogUpdate(CongViec cvUpdate){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_update_congviec,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();

        //anh xa
        EditText edtNgay = v.findViewById(R.id.edtDate);
        EditText edtTenCongViec = v.findViewById(R.id.edtTenCongViec);
        Button btnUpdate = v.findViewById(R.id.btnUpdate);
        Button btnCancle = v.findViewById(R.id.btnCancle);

        //set du lieu len
        edtNgay.setText(cvUpdate.getNgayThang());
        edtTenCongViec.setText(cvUpdate.getTenCongViec());

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ngayThang = edtNgay.getText().toString();
                String tenCongViec = edtTenCongViec.getText().toString();
                if(!isValidDate(ngayThang)){
                    Toast.makeText(context, "Vui Lòng nhập đúng định dạng DD/MM/YYYY", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(tenCongViec.length() < 1){
                    Toast.makeText(context, "Vui lòng nhập >= 1 kí tự", Toast.LENGTH_SHORT).show();
                    return;
                }

                CongViec cv = new CongViec(cvUpdate.getId(),ngayThang,tenCongViec,cvUpdate.getTrangThai(),cvUpdate.getEmail());
                boolean check = congViecDAO.updateRow(cv);
                if(check){
                    Toast.makeText(context, "Update thanh cong", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(congViecDAO.getListMail(cv.getEmail()));
                    notifyDataSetChanged();
                    dialog.dismiss();
                }
                else
                    Toast.makeText(context, "Update không thành công !!", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public boolean isValidDate(String date) {
        String regex = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(date);
        return matcher.matches();
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class CongViecHolder extends RecyclerView.ViewHolder {

        TextView tvNgayThang,tvTenCongViec;
        ImageView imgUpdate,imgDelete;
        CheckBox chkTrangThai;
        public CongViecHolder(@NonNull View itemView) {
            super(itemView);
            tvNgayThang = itemView.findViewById(R.id.tvDate);
            tvTenCongViec = itemView.findViewById(R.id.tvTitle);
            imgDelete = itemView.findViewById(R.id.imgDelete);
            imgUpdate = itemView.findViewById(R.id.imgUpdate);
            chkTrangThai = itemView.findViewById(R.id.chkStatus);
        }
    }
}
