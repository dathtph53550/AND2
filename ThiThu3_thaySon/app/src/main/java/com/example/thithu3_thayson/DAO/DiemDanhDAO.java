package com.example.thithu3_thayson.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thithu3_thayson.DTO.DiemDanh;
import com.example.thithu3_thayson.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class DiemDanhDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public DiemDanhDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<DiemDanh> getList(){
        ArrayList<DiemDanh> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM DIEMDANH", null);
        if( c != null && c.getCount() > 0 ){
            c.moveToFirst();
            do {
                int id = c.getInt(0);
                String ma = c.getString(1);
                String ten = c.getString(2);
                String email = c.getString(3);
                int tong_vang = c.getInt(4);
                list.add(new DiemDanh(id,ma,ten,email,tong_vang));
            }while (c.moveToNext());
        }
        return list;
    }

    public  int addRow(DiemDanh dd){
        ContentValues v = new ContentValues();
        v.put("MASV",dd.getMa());
        v.put("HOTEN",dd.getHoTen());
        v.put("EMAIL",dd.getEmail());
        v.put("TONGVANG",dd.getTong_Vang());
        int kq = (int) db.insert("DIEMDANH",null,v);
        return kq;
    }

    public boolean deleteRow(DiemDanh dd){
        long kq = db.delete("DIEMDANH","ID = ?",new String[]{String.valueOf(dd.getId())});
        return kq > 0;
    }


}
