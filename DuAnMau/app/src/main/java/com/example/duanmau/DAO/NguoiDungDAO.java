package com.example.duanmau.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.duanmau.DTO.NguoiDung;
import com.example.duanmau.DbHelper.MyDbHelper;

public class NguoiDungDAO {
    private MyDbHelper dbHelper;
    SharedPreferences sharedPreferences;

    public NguoiDungDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        sharedPreferences = context.getSharedPreferences("datauser",Context.MODE_PRIVATE);
    }

    //kiem tra thong tin dang nhap
    public boolean KiemTraDangNhap(String user, String password){
        SQLiteDatabase sqLiteDatabase = dbHelper.getReadableDatabase();
        Cursor cursor = sqLiteDatabase.rawQuery("SELECT * FROM NGUOIDUNG WHERE TENDANGNHAP = ? AND MATKHAU = ?",new String[]{user,password});
        if(cursor.getCount() > 0){
            cursor.moveToFirst();
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putInt("role", cursor.getInt(6));
            editor.apply();
        }
        return cursor.getCount() > 0;
    }

    public boolean dangKyTaiKhoan(NguoiDung nguoiDung){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("TENNGUOIDUNG",nguoiDung.getTenND());
        v.put("SODIENTHOAI",nguoiDung.getSDT());
        v.put("DIACHI",nguoiDung.getDiaChi());
        v.put("TENDANGNHAP",nguoiDung.getTenDangNhap());
        v.put("MATKHAU",nguoiDung.getMatKhau());
        v.put("ROLE",1);
        long check = db.insert("NGUOIDUNG", null,v);
        return check != -1;
    }

    public boolean checkEmail(String email){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        Cursor c = db.rawQuery("SELECT TENDANGNHAP FROM NGUOIDUNG",null);
        if(c.getCount() > 0 && c != null){
            c.moveToFirst();
            do{
                String dbEmail = c.getString(0);
                if (email.equals(dbEmail)) {
                    return false; // Email đã tồn tại
                }
            }while (c.moveToNext());
            c.close();
        }
        return true;
    }


}
