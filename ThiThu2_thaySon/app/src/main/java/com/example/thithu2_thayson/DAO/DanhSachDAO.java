package com.example.thithu2_thayson.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.thithu2_thayson.DTO.DanhSach;
import com.example.thithu2_thayson.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class DanhSachDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public DanhSachDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<DanhSach> getList(){
        ArrayList<DanhSach> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM DanhSachThi",null);
        if(c != null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                int id = c.getInt(0);
                String ngayThi = c.getString(1);
                int caThi = c.getInt(2);
                String phongThi = c.getString(3);
                String tenMon = c.getString(4);
                DanhSach ds = new DanhSach(id,ngayThi,caThi,phongThi,tenMon);
                // Tạo đối tượng DTO
                // thêm objCat vào list
                list.add( ds );
            }while (c.moveToNext());
        }
        return  list;
    }

    public int AddRow(DanhSach ds){
        ContentValues v = new ContentValues();
        v.put("NgayThi",ds.getNgayThi());
        v.put("Ca",ds.getCaThi());
        v.put("PhongThi",ds.getPhongThi());
        v.put("TenMon",ds.getTenMon());
        int kq = (int) db.insert("DanhSachThi", null, v );
        return kq;

    }

    public boolean updateRow(DanhSach ds){
        // tạo đối tượng truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("NgayThi",ds.getNgayThi());
        v.put("Ca",ds.getCaThi());        // tạo đk update
        v.put("PhongThi",ds.getPhongThi());        // tạo đk update
        v.put("TenMon",ds.getTenMon());
        String [] dieu_kien = {String.valueOf(ds.getId())};
        // thực thi lệnh cập nhật
        long kq = db.update("DanhSachThi", v,"ID = ?", dieu_kien );
        return kq > 0; // nếu update thành công thì kq >0
    }

    public boolean deleteRow (DanhSach ds){
        // tạo đk update
        String [] dieu_kien = { String.valueOf(  ds.getId()  ) };
        long kq = db.delete("DanhSachThi", "ID = ?", dieu_kien );
        return kq>0;
    }
}
