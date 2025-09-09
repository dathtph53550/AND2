package com.ducna.ph53199.ducnaph53199_asm_dam.adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ducna.ph53199.ducnaph53199_asm_dam.dao.ThanhVienDAO;
import com.ducna.ph53199.ducnaph53199_asm_dam.model.PhieuMuon;
import com.ducna.ph53199.ducnaph53199_asm_dam.model.ThanhVien;
import com.ducnaph53199_asm_dam.R;

import java.util.ArrayList;

public class ThanhVienAdapter extends RecyclerView.Adapter<ThanhVienAdapter.ViewHolder>{
    private  Context context;
    private ArrayList<ThanhVien> list;
    private ThanhVienDAO thanhVienDAO;
    private View v;

    public ThanhVienAdapter(Context context, ArrayList<ThanhVien> list, ThanhVienDAO thanhVienDAO) {
        this.context = context;
        this.list = list;
        this.thanhVienDAO = thanhVienDAO;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View view = inflater.inflate(R.layout.item_recycler_thanhvien, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            holder.txtMaTV.setText("Mã TV:" +list.get(position).getMatv());
            holder.txtHoTen.setText("Họ tên:" +list.get(position).getHoten());
            holder.txtNamSinh.setText("Năm sinh:" +list.get(position).getNamsinh());

            holder.ivEdit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showDiaglogCapNhatTT(list.get(holder.getAdapterPosition()));
                }
            });


            holder.ivDel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int check = thanhVienDAO.xoaThongTinTV(list.get(holder.getAdapterPosition()).getMatv());
                    switch (check){
                        case 1:
                            Toast.makeText(context, "Xóa thành viên thành công", Toast.LENGTH_SHORT).show();
                            loadData();
                            break;
                        case 0:
                            Toast.makeText(context, "Xóa thất bại", Toast.LENGTH_SHORT).show();
                            break;
                        case -1:
                            Toast.makeText(context, "Thành viên tồn tại phiếu mượn, không được phép xóa", Toast.LENGTH_SHORT).show();
                            break;
                        default:
                            break;
                    }
                }
            });

            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    showThongTin(list.get(position));
                }
            });
    }

    public void showThongTin(ThanhVien tv){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View v = ((Activity)context).getLayoutInflater().inflate(R.layout.dialog_show,null);
        builder.setView(v);
        AlertDialog dialog =builder.create();
        dialog.show();

        //anh xa
        TextView tvMa = v.findViewById(R.id.tvMa);
        TextView tvTen = v.findViewById(R.id.tvTen);
        TextView tvNamSinh = v.findViewById(R.id.tvNamSinh);

        tvMa.setText("Mã TV : " + tv.getMatv());
        tvTen.setText("Tên TV: " + tv.getHoten());
        tvNamSinh.setText("Năm Sinh TV : " + tv.getNamsinh());


    }



    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtMaTV, txtHoTen, txtNamSinh;
        ImageView ivDel, ivEdit;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtMaTV = itemView.findViewById(R.id.txtMaTV);
            txtHoTen = itemView.findViewById(R.id.txtHoTen);
            txtNamSinh = itemView.findViewById(R.id.txtNamSinh);
            ivEdit = itemView.findViewById(R.id.ivEdit);
            ivDel = itemView.findViewById(R.id.ivDel);
        }
    }

    private void showDiaglogCapNhatTT(ThanhVien thanhVien) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater layoutInflater = ((Activity)context).getLayoutInflater();
        View view= layoutInflater.inflate(R.layout.dialog_chinhsua_thanhvien, null);
        builder.setView(view);

        TextView txtMaTv = view.findViewById(R.id.txtMaTV);
        EditText edtHoTen = view.findViewById(R.id.edtHoTen);
        EditText edtNamSinh = view.findViewById(R.id.edtNamSinh);

        txtMaTv.setText("Mã TV: " +thanhVien.getMatv());
        edtHoTen.setText(thanhVien.getHoten());
        edtNamSinh.setText(thanhVien.getNamsinh());

        builder.setNegativeButton("Cập nhật", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {
                String hoten = edtHoTen.getText().toString();
                String namsinh = edtNamSinh.getText().toString();
                int id = thanhVien.getMatv();

                boolean check = thanhVienDAO.capNhatThongTinTV(id, hoten, namsinh);
                if (check){
                    Toast.makeText(context, "Cập nhật thông tin thành công", Toast.LENGTH_SHORT).show();
                    loadData();
                }else {
                    Toast.makeText(context, "Cập nhật thông tin thất bại", Toast.LENGTH_SHORT).show();
                }
            }
        });

        builder.setPositiveButton("Hủy", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {

            }
        });

        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }

    private  void loadData(){
        list.clear();
        list = thanhVienDAO.getDSThanhVien();
        notifyDataSetChanged();
    }
}
