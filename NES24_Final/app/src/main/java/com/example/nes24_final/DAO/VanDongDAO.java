package com.example.nes24_final.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.example.nes24_final.DTO.BietOn;
import com.example.nes24_final.DTO.VanDong;
import com.example.nes24_final.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class VanDongDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public VanDongDAO (Context context){
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public int addVanDong(VanDong vanDong){
        ContentValues v = new ContentValues();
        v.put("NGAYGIOCAPNHAT", vanDong.getNgayGio());
        v.put("SOBUOCCHAN", vanDong.getSoBuocChan());
        v.put("ID_USER",vanDong.getId_user());
        int kq = (int)db.insert("VANDONG",null,v);
        return kq;
    }


}
