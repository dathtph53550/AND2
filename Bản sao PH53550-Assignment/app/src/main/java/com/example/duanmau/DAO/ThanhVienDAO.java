package com.example.duanmau.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.duanmau.DTO.ThanhVienDTO;
import com.example.duanmau.DbHelper.MyDbHelper;

import java.util.ArrayList;
import java.util.List;

public class ThanhVienDAO {
    MyDbHelper myDbHelperThanhVien;
    SQLiteDatabase dbthanhvien;

    public ThanhVienDAO(Context context) {
        myDbHelperThanhVien = new MyDbHelper(context);
        dbthanhvien = myDbHelperThanhVien.getWritableDatabase();
    }

    public List<ThanhVienDTO> getAll() {
        String dl = "SELECT * FROM ThanhVien";
        List<ThanhVienDTO> list = getDate(dl);

        return list;
    }

    public int AddRowThanhVien(ThanhVienDTO obj) {
        ContentValues v = new ContentValues();
        v.put("MaThanhVien", obj.getMaThanhVien());
        v.put("HoTenTV", obj.getTenThanhvien());
        v.put("NamSinh", obj.getNamSinh());

        int check = (int) dbthanhvien.insert("ThanhVien", null, v);
        return check;
    }

    public int DeleteRow(int id) {
        int check = dbthanhvien.delete("ThanhVien", "MaThanhVien=?", new String[]{String.valueOf(id)});
        return check;
    }

    public int UpdateRow(ThanhVienDTO obj) {
        ContentValues v = new ContentValues();
        v.put("MaThanhVien", obj.getMaThanhVien());
        v.put("HoTenTV", obj.getTenThanhvien());
        v.put("NamSinh", obj.getNamSinh());

        int check = dbthanhvien.update("ThanhVien", v, "MaThanhVien=?", new String[]{String.valueOf(obj.getMaThanhVien())});
        return check;
    }

    public List<ThanhVienDTO> getDate(String dl, String... Arays) {
        ArrayList<ThanhVienDTO> list = new ArrayList<>();
        Cursor cursor = dbthanhvien.rawQuery(dl, Arays);
        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();
            do {
                ThanhVienDTO thanhVienDTO = new ThanhVienDTO();
                thanhVienDTO.setMaThanhVien(cursor.getInt(0));
                thanhVienDTO.setTenThanhvien(cursor.getString(1));
                thanhVienDTO.setNamSinh(cursor.getInt(2));
                list.add(thanhVienDTO);
            } while (cursor.moveToNext());
        }

        return list;
    }

    public ThanhVienDTO getID(String id) {
        String dl = "SELECT * FROM ThanhVien WHERE MaThanhVien = ?";
        List<ThanhVienDTO> list = getDate(dl, id);
        return list.get(0);
    }
}
