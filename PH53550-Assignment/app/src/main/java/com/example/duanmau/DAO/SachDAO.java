package com.example.duanmau.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.duanmau.DTO.SachDTO;
import com.example.duanmau.DbHelper.MyDbHelper;

import java.util.ArrayList;
import java.util.List;

public class SachDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase dbSach;

    public SachDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        dbSach = dbHelper.getWritableDatabase();
    }

    public List<SachDTO> getAllSach() {
        String dl = "SELECT * FROM Sach";
        List<SachDTO> listSach = getDate(dl);

        return listSach;
    }

    public int AddRowSach(SachDTO obj) {
        ContentValues v = new ContentValues();
        v.put("MaSach", obj.getMaSach());
        v.put("TenSach", obj.getTenSach());
        v.put("GiaThue", obj.getGiaThue());
        v.put("MaLoaiSach", obj.getMaLoaiSach());
        int check = (int) dbSach.insert("Sach", null, v);
        return check;
    }

    public int UpdateSach(SachDTO obj) {
        ContentValues v = new ContentValues();
        v.put("MaSach", obj.getMaSach());
        v.put("TenSach", obj.getTenSach());
        v.put("GiaThue", obj.getGiaThue());
        v.put("MaLoaiSach", obj.getMaLoaiSach());
        int check = dbSach.update("Sach", v, "MaSach=?", new String[]{String.valueOf(obj.getMaSach())});
        return check;
    }

    public int DeleteRowSach(int id) {
        int check = dbSach.delete("Sach", "MaSach=?", new String[]{String.valueOf(id)});
        return check;
    }

    public List<SachDTO> getDate(String dl, String... Arays) {
        ArrayList<SachDTO> listSach = new ArrayList<>();
        Cursor cursor = dbSach.rawQuery(dl, Arays);
        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();
            do {
                SachDTO sachDTO = new SachDTO();
                sachDTO.setMaSach(cursor.getInt(0));
                sachDTO.setTenSach(cursor.getString(1));
                sachDTO.setGiaThue(cursor.getInt(2));
                sachDTO.setMaLoaiSach(cursor.getInt(3));
                listSach.add(sachDTO);
            } while (cursor.moveToNext());
        }

        return listSach;
    }

    public SachDTO getID(String id) {
        String dl = "SELECT * FROM Sach WHERE MaSach = ?";
        List<SachDTO> list = getDate(dl, id);
        return list.get(0);
    }
}
