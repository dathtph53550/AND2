package com.example.duanmau.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.duanmau.DTO.LoaiSach;
import com.example.duanmau.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class LoaiSachDAO {
    MyDbHelper dbHelper;

    public LoaiSachDAO(Context context){
        dbHelper = new MyDbHelper(context);
    }


    public ArrayList<LoaiSach> getDSachLoaiSach(){
        ArrayList<LoaiSach> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM LOAISACH",null);
        if (c.getCount() > 0){
            c.moveToFirst();
            do{
                list.add(new LoaiSach(c.getInt(0),c.getString(1)));
            }while (c.moveToNext());
        }
        return list;
    }

    public boolean themLoaiSach(String tenLoai){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("TENLOAI",tenLoai);

        long check = db.insert("LOAISACH",null,v);
        return check != -1;
    }

    public boolean suaLoaiSach(LoaiSach ls){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("TENLOAI", ls.getTenLoai());
        int check = db.update("LOAISACH",v,"MALOAI = ?", new String[]{String.valueOf(ls.getMaLoai())});
        return check != 0;
    }

    public int xoaLoaiSach(int maLoai){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM SACH WHERE MALOAI = ?", new String[]{String.valueOf(maLoai)});
        if(c.getCount() > 0){
            return 0;
        }
        else{
            int check = db.delete("LOAISACH","MALOAI = ?", new String[]{String.valueOf(maLoai)});
            if (check == 0){
                return -1;
            }
            else {
                return 1;
            }
        }
    }
}
