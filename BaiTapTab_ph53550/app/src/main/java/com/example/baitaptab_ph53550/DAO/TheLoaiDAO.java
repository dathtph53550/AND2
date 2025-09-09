package com.example.baitaptab_ph53550.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.baitaptab_ph53550.DTO.TheLoai;
import com.example.baitaptab_ph53550.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class TheLoaiDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public TheLoaiDAO (Context context){
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public int AddRow(TheLoai tl){
        ContentValues v = new ContentValues();
        v.put("TENTHELOAI",tl.getTenTheLoai());
        int kq = (int) db.insert("THELOAI", null, v );
        return kq;
    }

    public ArrayList<TheLoai> getList(){
        ArrayList<TheLoai> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM THELOAI",null);
        if(c != null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                int id = c.getInt(0); // cột id
                String ten = c.getString(1); // cột name
                TheLoai tl = new TheLoai(id,ten);
                // Tạo đối tượng DTO
                // thêm objCat vào list
                list.add( tl );
            }while (c.moveToNext());
        }
        return  list;
    }

    public boolean updateRow(TheLoai tl){
        // tạo đối tượng truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("TENTHELOAI",tl.getTenTheLoai());
        // tạo đk update
        String [] dieu_kien = {String.valueOf(tl.getId())};
        // thực thi lệnh cập nhật
        long kq = db.update("THELOAI", v,"ID = ?", dieu_kien );
        return kq > 0; // nếu update thành công thì kq >0
    }
}
