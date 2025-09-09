package com.example.nes24_final.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.nes24_final.DTO.CongViec;
import com.example.nes24_final.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class CongViecDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public CongViecDAO(Context context){
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<CongViec> getList(){
        ArrayList<CongViec> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM CONGVIEC",null);
        if(c != null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                int id = c.getInt(0);
                String ngayThang = c.getString(1);
                String tenCongViec = c.getString(2);
                int trangThai = c.getInt(3);
                String email = c.getString(4);
                CongViec congViec = new CongViec(id,ngayThang,tenCongViec,trangThai,email);
                // Tạo đối tượng DTO
                // thêm objCat vào list
                list.add(congViec);
            }while (c.moveToNext());
        }
        return  list;
    }

    public ArrayList<CongViec> getListMail(String emaill){
        ArrayList<CongViec> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM CONGVIEC WHERE EMAIL = ?",new String[]{emaill});
        if(c != null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                int id = c.getInt(0);
                String ngayThang = c.getString(1);
                String tenCongViec = c.getString(2);
                int trangThai = c.getInt(3);
                String email = c.getString(4);
                CongViec congViec = new CongViec(id,ngayThang,tenCongViec,trangThai,email);
                // Tạo đối tượng DTO
                // thêm objCat vào list
                list.add(congViec);
            }while (c.moveToNext());
        }
        return  list;
    }

    public int addRow(CongViec cv){
        ContentValues v = new ContentValues();
        v.put("NGAYTHANG",cv.getNgayThang());
        v.put("TENCONGVIEC",cv.getTenCongViec());
        v.put("TRANGTHAI",cv.getTrangThai());
        v.put("EMAIL",cv.getEmail());
        int kq = (int)db.insert("CONGVIEC",null,v);
        return kq;
    }

    public boolean deleteRow (CongViec cv){
        // tạo đk update
        String [] dieu_kien = { String.valueOf(  cv.getId()  ) };
        long kq = db.delete("CONGVIEC", "ID = ?", dieu_kien );
        return kq>0;
    }

    public boolean deleteCongViec(int id){
        int row = db.delete("CONGVIEC","ID = ?", new String[]{String.valueOf(id)});
        return row != -1;
    }

    public boolean updateStatus(Integer id,boolean check){
        int statusValues = check ? 1 : 0;
        ContentValues v = new ContentValues();
        v.put("TRANGTHAI",statusValues);
        long row = db.update("CONGVIEC",v,"ID = ?",new String[]{String.valueOf(id)});
        return row != -1;
    }

    public boolean updateRow(CongViec cv){
        // tạo đối tượng truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("NGAYTHANG",cv.getNgayThang());
        v.put("TENCONGVIEC",cv.getTenCongViec());
        v.put("TRANGTHAI",cv.getTrangThai());
        v.put("EMAIL",cv.getEmail());
        // tạo đk update
        String [] dieu_kien = {String.valueOf(cv.getId())};
        // thực thi lệnh cập nhật
        long kq = db.update("CONGVIEC", v,"ID = ?", dieu_kien );
        return kq > 0; // nếu update thành công thì kq >0
    }


}
