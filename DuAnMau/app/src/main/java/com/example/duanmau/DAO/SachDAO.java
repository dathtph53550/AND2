package com.example.duanmau.DAO;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.duanmau.DTO.Sach;
import com.example.duanmau.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class SachDAO {
    MyDbHelper dbHelper;

    public SachDAO(Context context){
        dbHelper = new MyDbHelper(context);
    }

    public ArrayList<Sach> getDanhSach(){
        ArrayList<Sach> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        // SELECT s.MASACH, s.TENSACH, s.TACGIA,s.GIABAN,s.MALOAI, l.TENLOAI FROM SACH s,LOAISACH l WHERE s.MALOAI = l.MALOAI
        Cursor c = db.rawQuery("SELECT s.MASACH, s.TENSACH, s.TACGIA,s.GIABAN,s.MALOAI, l.TENLOAI FROM SACH s,LOAISACH l WHERE s.MALOAI = l.MALOAI ",null);
        if(c.getCount() > 0){
            c.moveToFirst();
            do {
                Sach sach = new Sach(c.getInt(0),c.getString(1),c.getString(2),c.getInt(3),c.getInt(4),c.getString(5));
                list.add(sach);
            }while (c.moveToNext());
        }
        return list;
    }

}
