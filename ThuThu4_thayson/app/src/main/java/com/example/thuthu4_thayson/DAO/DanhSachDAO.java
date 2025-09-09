package com.example.thuthu4_thayson.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thuthu4_thayson.DTO.DiemDanh;
import com.example.thuthu4_thayson.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class DanhSachDAO {

    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public DanhSachDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<DiemDanh> getList(){
        ArrayList<DiemDanh> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM DIEMDANH", null);
        if(c.getCount() > 0 && c != null){
            c.moveToFirst();
            do {
                int id = c.getInt(0);
                String ma = c.getString(1);
                String ten = c.getString(2);
                String email = c.getString(3);
                int tongVang = c.getInt(4);
                DiemDanh diemDanh = new DiemDanh(id,ma,ten,email,tongVang);
                list.add(diemDanh);
            }while (c.moveToNext());
            c.close();
        }
        return list;
    }

    public int addRow(DiemDanh diemDanh){
        ContentValues v = new ContentValues();
        v.put("MASV",diemDanh.getMasv());
        v.put("HOTEN",diemDanh.getHoTen());
        v.put("TONGVANG",diemDanh.getTongVang());
        int kq = (int)db.insert("DIEMDANH",null,v);
        return kq;
    }

    public  boolean deleteRow(DiemDanh diemDanh){
        long check = db.delete("DIEMDANH","ID = ?", new String[]{String.valueOf(diemDanh.getId())});
        return check != 0;
    }
}
