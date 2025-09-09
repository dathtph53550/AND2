package com.example.thithu6.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thithu6.DTO.NhanSu;
import com.example.thithu6.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class DanhSachDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public DanhSachDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<NhanSu> getList(){
        ArrayList<NhanSu> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM NHANSU",null);
        if(c.getCount() > 0 && c != null){
            c.moveToFirst();
            do {
                String ma = c.getString(0);
                String ten = c.getString(1);
                int tuoi = c.getInt(2);
                NhanSu ns = new NhanSu(ma,ten,tuoi);
                list.add(ns);
            }while (c.moveToNext());
            c.close();
        }
        return list;
    }

    public boolean updateRow(NhanSu nhanSu){
        ContentValues v = new ContentValues();
        v.put("MANV", nhanSu.getManv());
        v.put("HOTEN", nhanSu.getHoTen());
        v.put("TUOI", nhanSu.getTuoi());
        long kq = db.update("NHANSU", v,"MANV = ?", new String[]{nhanSu.getManv()});
        return kq != 0;
    }

    public boolean deleteRow(NhanSu nhanSu){
        long kq = db.delete("NHANSU","MANV = ?", new String[]{nhanSu.getManv()});
        return kq != 0;
    }
}
