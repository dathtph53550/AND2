package com.example.nes24_final.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.nes24_final.DTO.BietOn;
import com.example.nes24_final.DTO.ThongTin;
import com.example.nes24_final.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class ThongTinDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public ThongTinDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<ThongTin> getList(){
        ArrayList<ThongTin> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM TAIKHOAN",null);
        if(c != null && c.getCount() > 0){
            c.moveToFirst();
            do{
                int id = c.getInt(0);
                String username = c.getString(1);
                String email = c.getString(2);
                String matkhau = c.getString(3);
                int vaitro = c.getInt(4);
                String chieuCao = c.getString(5);
                String canNang = c.getString(6);
                String gioiTinh = c.getString(7);
                String BMI = c.getString(8);
                ThongTin thongTin = new ThongTin(username,email,matkhau,vaitro,chieuCao,canNang,gioiTinh,BMI);
                list.add(thongTin);
            }while (c.moveToNext());
        }
        return list;
    }

    public boolean updateRow(ThongTin tt){
        // tạo đối tượng truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("CHIEUCAO",tt.getChieuCao());
        v.put("CANNANG",tt.getCanNang());
        v.put("GIOITINH",tt.getGioiTinh());
        Double BMI = Double.parseDouble(tt.getCanNang()) / (  Double.parseDouble(tt.getChieuCao()) * Double.parseDouble(tt.getChieuCao()));
        String format = String.format("%.2f",BMI);
        v.put("BMI",format);
        String [] dieu_kien = {String.valueOf(tt.getEmail())};
        // thực thi lệnh cập nhật
        long kq = db.update("TAIKHOAN", v,"EMAIL = ?", dieu_kien );
        return kq > 0; // nếu update thành công thì kq >0
    }

    public boolean updateRowThongTin(ThongTin tt){
        // tạo đối tượng truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("USERNAME",tt.getUsername());
        v.put("EMAIL",tt.getEmail());
        v.put("CHIEUCAO",tt.getChieuCao());
        v.put("CANNANG",tt.getCanNang());
        v.put("GIOITINH",tt.getGioiTinh());
        Double BMI = Double.parseDouble(tt.getCanNang()) / (  Double.parseDouble(tt.getChieuCao()) * Double.parseDouble(tt.getChieuCao()));
        String format = String.format("%.2f",BMI);
        v.put("BMI",format);
        String [] dieu_kien = {String.valueOf(tt.getId())};
        // thực thi lệnh cập nhật
        long kq = db.update("TAIKHOAN", v,"EMAIL = ?", dieu_kien );
        return kq > 0; // nếu update thành công thì kq >0
    }

    public boolean updateRowThongTin1(ThongTin tt){
        // tạo đối tượng truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("USERNAME",tt.getUsername());
        v.put("EMAIL",tt.getEmail());
        v.put("CHIEUCAO",tt.getChieuCao());
        v.put("CANNANG",tt.getCanNang());
        v.put("GIOITINH",tt.getGioiTinh());
        Double BMI = Double.parseDouble(tt.getCanNang()) / (  Double.parseDouble(tt.getChieuCao()) * Double.parseDouble(tt.getChieuCao()));
        String format = String.format("%.2f",BMI);
        v.put("BMI",format);
        String [] dieu_kien = {String.valueOf(tt.getId())};
        // thực thi lệnh cập nhật
        long kq = db.update("TAIKHOAN", v,"ID = ?", dieu_kien );
        return kq > 0; // nếu update thành công thì kq >0
    }

    public ArrayList<ThongTin> getListMoi(String emailLogin){
        ArrayList<ThongTin> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM TAIKHOAN WHERE EMAIL = ?",new String[]{emailLogin});
        if(c != null && c.getCount() > 0 && c.getCount() < 2){
            c.moveToFirst();
            do{

                int id = c.getInt(0);
                String username = c.getString(1);
                String email = c.getString(2);
                String matkhau = c.getString(3);
                int vaitro = c.getInt(4);
                String chieuCao = c.getString(5);
                String canNang = c.getString(6);
                String gioiTinh = c.getString(7);
                String BMI = c.getString(8);
                ThongTin thongTin = new ThongTin(username,email,matkhau,vaitro,chieuCao,canNang,gioiTinh,BMI);
                list.add(thongTin);
            }while (c.moveToNext());
        }
        return list;
    }

    public ArrayList<ThongTin> getListMoiFinal(String emailLogin){
        ArrayList<ThongTin> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM TAIKHOAN WHERE EMAIL = ?",new String[]{emailLogin});
        if(c != null && c.getCount() > 0 && c.getCount() < 2){
            c.moveToFirst();
            do{
                int id = c.getInt(0);
                String username = c.getString(1);
                String email = c.getString(2);
                String matkhau = c.getString(3);
                int vaitro = c.getInt(4);
                String chieuCao = c.getString(5);
                String canNang = c.getString(6);
                String gioiTinh = c.getString(7);
                String BMI = c.getString(8);
                ThongTin thongTin = new ThongTin(username,email,matkhau,vaitro,chieuCao,canNang,gioiTinh,BMI);
                list.add(thongTin);
            }while (c.moveToNext());
        }
        return list;
    }

    public boolean isColumnValueCHIEUCAO(String email) {
        boolean isNull = false;
        Cursor c = null;
        try {
            c = db.rawQuery("SELECT CHIEUCAO FROM TAIKHOAN WHERE EMAIL = ? AND BMI IS NULL", new String[]{email});
            if (c != null && c.getCount() > 0) {
                isNull = true;
            }
        } finally {
            if (c != null) {
                c.close();
            }
        }
        return isNull;
    }

    public boolean isColumnValueCANNANG(String email) {
        boolean isNull = false;
        Cursor c = null;
        try {
            c = db.rawQuery("SELECT CANNANG FROM TAIKHOAN WHERE EMAIL = ? AND BMI IS NULL", new String[]{email});
            if (c != null && c.getCount() > 0) {
                isNull = true;
            }
        } finally {
            if (c != null) {
                c.close();
            }
        }
        return isNull;
    }

    public boolean isColumnValueGIOITINH(String email) {
        boolean isNull = false;
        Cursor c = null;
        try {
            c = db.rawQuery("SELECT GIOITINH FROM TAIKHOAN WHERE EMAIL = ? AND BMI IS NULL", new String[]{email});
            if (c != null && c.getCount() > 0) {
                isNull = true;
            }
        } finally {
            if (c != null) {
                c.close();
            }
        }
        return isNull;
    }

    public String getBMI(String email){
        String bmi = null;
        Cursor c = db.rawQuery("SELECT BMI FROM TAIKHOAN WHERE EMAIL = ?", new String[]{email});
        if(c != null && c.getCount() > 0){
            c.moveToFirst();
            do{
                bmi = c.getString(0);
            }while (c.moveToNext());
        }
        return bmi;
    }

    public String getEmail(String emaill){
        String email = null;
        Cursor c = db.rawQuery("SELECT EMAIL FROM TAIKHOAN WHERE EMAIL = ?",new String[]{emaill});
        if(c != null && c.getCount() > 0){
            c.moveToFirst();
            do {
                email = c.getString(0);
            }while (c.moveToNext());
        }
        return email;
    }

    public int getThongTinID(String emaill){
        int id = 1;
        Cursor c = db.rawQuery("SELECT ID FROM TAIKHOAN WHERE EMAIL = ?",new String[]{emaill});
        if(c != null && c.getCount() > 0){
            c.moveToFirst();
            do {
                id = c.getInt(0);
            }while (c.moveToNext());
        }
        return id;
    }

}
