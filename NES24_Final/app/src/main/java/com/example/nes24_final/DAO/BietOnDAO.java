package com.example.nes24_final.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.nes24_final.DTO.BietOn;
import com.example.nes24_final.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class BietOnDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public BietOnDAO(Context context){
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<BietOn> getList(){
        ArrayList<BietOn> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM BAIVIET",null);
        if(c != null && c.getCount() > 0){
            c.moveToFirst();
            do{
                int id = c.getInt(0);
                String noidung = c.getString(1);
                String ngayTao = c.getString(2);
                int id_user = c.getInt(3);
                BietOn bietOn = new BietOn(id,ngayTao,noidung,id_user);
                list.add(bietOn);
            }while (c.moveToNext());
        }
        return list;
    }

    public int AddRow(BietOn bietOn){
        ContentValues v = new ContentValues();
        v.put("NOIDUNG",bietOn.getNoiDung());
        v.put("NGAYGIOTAO",bietOn.getNgayGio());
        v.put("ID_USER", bietOn.getId_user());
        int kq = (int) db.insert("BAIVIET",null,v);
        return kq;
    }

    public boolean updateRow(BietOn bietOn){
        // tạo đối tượng truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("NOIDUNG",bietOn.getNoiDung());
        v.put("NGAYGIOTAO",bietOn.getNgayGio());        // tạo đk update
        v.put("ID_USER",bietOn.getId_user() + 1);
        String [] dieu_kien = {String.valueOf(bietOn.getId())};
        // thực thi lệnh cập nhật
        long kq = db.update("BAIVIET", v,"ID = ?", dieu_kien );
        return kq > 0; // nếu update thành công thì kq >0
    }


    public boolean deleteRow (BietOn bietOn){
        // tạo đk update
        String [] dieu_kien = { String.valueOf(  bietOn.getId()  ) };
        long kq = db.delete("BAIVIET", "ID = ?", dieu_kien );
        return kq>0;
    }



}
