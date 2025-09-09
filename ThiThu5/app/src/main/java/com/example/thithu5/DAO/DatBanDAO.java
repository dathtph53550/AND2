package com.example.thithu5.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thithu5.DTO.DatBan;
import com.example.thithu5.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class DatBanDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public DatBanDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<DatBan> getList(){
        ArrayList<DatBan> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM DATBAN", null);
        if(c.getCount() > 0 && c != null){
            c.moveToFirst();
            do {
                int id = c.getInt(0);
                int soBan = c.getInt(1);
                String thoGian = c.getString(2);
                String ghiChu = c.getString(3);
                DatBan datBan = new DatBan(id,soBan,thoGian,ghiChu);
                list.add(datBan);
            }while (c.moveToNext());
            c.close();
        }
        return list;
    }

    public int addRow(DatBan datBan){
        ContentValues v = new ContentValues();
        v.put("SOBAN", datBan.getSoBan());
        v.put("GHICHU",datBan.getGhiChu());
        v.put("THOIGIAN", datBan.getThoiGian());
        int kq = (int)db.insert("DATBAN",null,v);
        return kq;
    }

    public boolean deleteRow(DatBan datBan){
        long kq = db.delete("DATBAN", "ID = ?", new String[]{String.valueOf(datBan.getId())});
        return kq != 0;
    }

    public boolean updateRow(DatBan datBan){
        ContentValues v = new ContentValues();
        v.put("SOBAN", datBan.getSoBan());
        v.put("GHICHU", datBan.getGhiChu());
        v.put("THOIGIAN", datBan.getThoiGian());
        int kq = db.update("DATBAN", v,"ID = ?", new String[]{String.valueOf(datBan.getId())});
        return kq != 0;
    }
}
