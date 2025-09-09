package com.example.duanmau.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.duanmau.DTO.LoaiSachDTO;
import com.example.duanmau.DbHelper.MyDbHelper;

import java.util.ArrayList;
import java.util.List;

public class LoaiSachDAO {

    MyDbHelper dbHelper;
    SQLiteDatabase dbloaiSach;

    public LoaiSachDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        dbloaiSach = dbHelper.getWritableDatabase();

    }
    public List<LoaiSachDTO> getAllLoaiSach() {

        String dl = "SELECT * FROM LoaiSach";
        List<LoaiSachDTO> listLoaiSach =getDate(dl);

        return listLoaiSach;
    }
    public int AddRowLoaiSach (LoaiSachDTO objloaisach) {
        ContentValues v = new ContentValues();
        v.put("MaLoaiSach", objloaisach.getMaLoaiSach());
        v.put("TenLoaiSach", objloaisach.getTenLoaiSach());
        int loaisach = (int) dbloaiSach.insert("LoaiSach", null, v);

        return loaisach;

    }
    public int DeleteRow (int id) {
        int check = dbloaiSach.delete("LoaiSach", "MaLoaiSach=?", new String[]{String.valueOf(id)});
        return check;
    }
    public int Upddate (LoaiSachDTO objloaisach) {
        ContentValues v = new ContentValues();
        v.put("MaLoaiSach", objloaisach.getMaLoaiSach());
        v.put("TenLoaiSach", objloaisach.getTenLoaiSach());
        int loaisach = dbloaiSach.update("LoaiSach", v, "MaLoaiSach=?", new String[]{String.valueOf(objloaisach.getMaLoaiSach())});
        return loaisach;
    }
    public List<LoaiSachDTO> getDate (String dl, String... Arays) {
        ArrayList<LoaiSachDTO> listLoaiSach = new ArrayList<>();
        Cursor cursor = dbloaiSach.rawQuery(dl, Arays);
        if (cursor != null && cursor.getCount() > 0 ) {
            cursor.moveToFirst();
            do {
                LoaiSachDTO loaiSachDTO = new LoaiSachDTO();
                loaiSachDTO.setMaLoaiSach(cursor.getInt(0));
                loaiSachDTO.setTenLoaiSach(cursor.getString(1));
                listLoaiSach.add(loaiSachDTO);
            } while (cursor.moveToNext());

        }

        return listLoaiSach;

    }
    public LoaiSachDTO getID (String id ) {
        String dl = "SELECT * FROM LoaiSach WHERE MaLoaiSach = ?";
        List<LoaiSachDTO> list =getDate(dl,id);
        return list.get(0);

    }



}
