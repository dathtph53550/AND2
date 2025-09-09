package com.example.nes24_final.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.nes24_final.DbHelper.MyDbHelper;

public class NguoiDungDao {
    private MyDbHelper dbHelper;
    SQLiteDatabase db;

    public NguoiDungDao(Context context){
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    //login
    public  boolean checkLogin(String email,String pass,String vaiTro){
        SQLiteDatabase data = dbHelper.getReadableDatabase();
        Cursor cursor = data.rawQuery("SELECT USERNAME,EMAIL,MATKHAU FROM TAIKHOAN WHERE EMAIL = ? AND MATKHAU = ? AND VAITRO = ?",new String[]{email,pass,vaiTro});
        return cursor.getCount() > 0;
    }

    public boolean register(String username,String email,String pass,int vaiTro){
        ContentValues v = new ContentValues();
        v.put("USERNAME",username);
        v.put("EMAIL", email);
        v.put("MATKHAU",pass);
        v.put("VAITRO", vaiTro == 0 ? "Người Dùng" : ( vaiTro == 1 ? "Admin" : "Chuyên Gia"));
        long check = db.insert("TAIKHOAN",null,v);
        return check != -1;
    }
}
