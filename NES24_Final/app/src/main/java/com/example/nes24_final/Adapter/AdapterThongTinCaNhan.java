package com.example.nes24_final.Adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nes24_final.DAO.ThongTinDAO;
import com.example.nes24_final.DTO.ThongTin;
import com.example.nes24_final.R;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AdapterThongTinCaNhan extends RecyclerView.Adapter<AdapterThongTinCaNhan.ThongTinHolder> {
    Context context;
    ArrayList<ThongTin> list;

    public  ThongTinDAO thongTinDAO;
    String extraString;

    public AdapterThongTinCaNhan(Context context, ArrayList<ThongTin> list, ThongTinDAO thongTinDAO) {
        this.context = context;
        this.list = list;
        this.thongTinDAO = thongTinDAO;
    }

    public AdapterThongTinCaNhan(Context context, ArrayList<ThongTin> list, ThongTinDAO thongTinDAO, String extraString) {
        this.context = context;
        this.list = list;
        this.thongTinDAO = thongTinDAO;
        this.extraString = extraString;
    }

    @NonNull
    @Override
    public ThongTinHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.layout_thongtin,parent,false);
        return new ThongTinHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ThongTinHolder holder, int position) {
        ThongTin tt = list.get(position);
        holder.tvTenNguoiDung.setText(tt.getUsername());
        holder.tvEmail.setText(tt.getEmail());
        holder.tvChieuCao.setText(tt.getChieuCao() + " mét");
        holder.tvCanNang.setText(tt.getCanNang() + "kg");
        holder.tvVaiTro.setText(tt.getVaiTro() == 0 ? "Người Dùng" : (tt.getVaiTro() == 1 ? "Admin" : "Chuyên Gia"));
        holder.tvGioiTinh.setText(tt.getGioiTinh());
        holder.tvBMI.setText(tt.getBMI());

        holder.btnThayDoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("stringg", "onClick: "+ extraString);
                ThongTin tt = list.get(position);
                tt.setId(thongTinDAO.getThongTinID(extraString));
                DialogThayDoi(tt);
            }
        });


    }

    @Override
    public int getItemCount() {
        return list.size();
    }


    public void DialogThayDoi(ThongTin ttUpdate){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        LayoutInflater inflater = ((Activity)context).getLayoutInflater();
        View v = inflater.inflate(R.layout.dialog_thay_doi_thong_tin,null);
        builder.setView(v);
        AlertDialog dialog = builder.create();

        //anh xa
        EditText edtUser = v.findViewById(R.id.edtUsername);
        EditText edtEmail = v.findViewById(R.id.edtEmail);
        EditText edtChieuCao = v.findViewById(R.id.edtChieuCao);
        EditText edtCanNang = v.findViewById(R.id.edtCanNang);
        EditText edtGioiTinh = v.findViewById(R.id.edtGioiTinh);
        Button btnCapNhatThongTin = v.findViewById(R.id.btnCapNhatThongTin);

        //set du lieu
        edtUser.setText(ttUpdate.getUsername());
        edtEmail.setText(ttUpdate.getEmail());
        edtChieuCao.setText(ttUpdate.getChieuCao());
        edtCanNang.setText(ttUpdate.getCanNang());
        edtGioiTinh.setText(ttUpdate.getGioiTinh());

        btnCapNhatThongTin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = edtUser.getText().toString();
                String email = edtEmail.getText().toString();
                String chieucaoStr = edtChieuCao.getText().toString();
                String cannangStr = edtCanNang.getText().toString();
                String gioitinh = edtGioiTinh.getText().toString();

                if(user.length() < 1){
                    Toast.makeText(context, "Vui long nhập đúng !1", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(!isValidEmail(email)){
                    Toast.makeText(context, "Vui lòng nhập đúng định dạng email", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(!isValidDecimalWithM(chieucaoStr)){
                    Toast.makeText(context, "Vui lòng nhập chiều cao theo mét ví dụ : 1.65", Toast.LENGTH_SHORT).show();
                    return;
                }
                else if(Integer.parseInt(cannangStr) > 140){
                    Toast.makeText(context, "Cân nặng quá lớn !!", Toast.LENGTH_SHORT).show();
                    return;
                }

                double chieuCao = Double.parseDouble(chieucaoStr);
                double canNang = Double.parseDouble(cannangStr);
                double BMI = canNang / (chieuCao * chieuCao);
                String BMIFormatted = String.format("%.2f", BMI);

                ThongTin tt = new ThongTin(ttUpdate.getId(),user,thongTinDAO.getEmail(email),ttUpdate.getMatkhau(),ttUpdate.getId(),chieucaoStr,cannangStr,gioitinh,BMIFormatted);
                boolean check = thongTinDAO.updateRowThongTin1(tt);
                if(check){
                    Toast.makeText(context, "Update thanh cong", Toast.LENGTH_SHORT).show();
                    list.clear();
                    list.addAll(thongTinDAO.getListMoi(thongTinDAO.getEmail(email)));
                    notifyDataSetChanged();
                    dialog.dismiss();
                }
                else
                    Toast.makeText(context, "Update khong thanh cong", Toast.LENGTH_SHORT).show();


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

    public boolean isValidEmail(String email) {
        String emailPattern = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
        return email.matches(emailPattern);
    }

    public static boolean isValidDecimalWithM(String input) {
        String regex = "^\\d+\\.\\d{2}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        return matcher.matches();
    }




    class ThongTinHolder extends RecyclerView.ViewHolder{
        TextView tvTenNguoiDung,tvEmail,tvVaiTro,tvChieuCao,tvCanNang,tvGioiTinh,tvBMI;
        Button btnThayDoi;


        public ThongTinHolder(@NonNull View itemView){
            super(itemView);
            tvTenNguoiDung = itemView.findViewById(R.id.tvTenNguoiDung);
            tvEmail = itemView.findViewById(R.id.tvEmailNguoiDung);
            tvVaiTro = itemView.findViewById(R.id.tvVaiTroNguoiDung);
            tvChieuCao = itemView.findViewById(R.id.tvChieuCaoNguoiDung);
            tvCanNang = itemView.findViewById(R.id.tvCanNangNguoiDung);
            tvGioiTinh = itemView.findViewById(R.id.tvGioiTinhNguoiDung);
            tvBMI = itemView.findViewById(R.id.tvBMINguoiDung);
            btnThayDoi = itemView.findViewById(R.id.btnThayDoiThongTin);

        }
    }
}
