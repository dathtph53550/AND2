package com.example.demosqlite.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.demosqlite.DbHelper.MyDbHelper;
import com.example.demosqlite.Model.CatModel;

import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

public class CatDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public CatDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase(); // khoi tao doi tuong db
    }
    // cac ham tuong tac co so du lieu: Lấy 1 bản ghi, lấy nhiều bản ghi, thêm , sửa ,xoá
    // Hàm thêm
    public int addRow(CatModel objCat){
        ContentValues v = new ContentValues();
        v.put("name", objCat.getName());
        int kq = (int) db.insert("tb_cat",null, v);
        return kq;
    }
    //LẤY DANH SÁCH BẢN GHI
    public ArrayList<CatModel> getList(){
        ArrayList<CatModel> listCat = new ArrayList<>();
            Cursor c = db.rawQuery("SELECT id,name FROM tb_cat;",null);
            //getCount : có dữ liệu thì mới thực hiện thêm vào danh sách
            if(c != null && c.getCount() > 0){
                c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu tiên của bảng kết quả
                // dùng vòng lặp while để duyệt kết quả và đưa dữ liệu vào listCat
                do{
                    //biết thứ tự cột : id là 0, name là 1
                    // xác định kiểu dữ liệu : id là số nguyên, name là chuỗi
                    int id = c.getInt(0); // cột id
                    String name = c.getString(1); // cột name
                    CatModel objCat = new CatModel();
                    objCat.setId(id);
                    objCat.setName(name);
                    //thêm objCat vào listCat
                    listCat.add(objCat);
//                listCat.add(new CatModel(c.getInt(0),c.getString(1))); cách 2
                }while (c.moveToNext());
            }
        return listCat;
    }


    // Hàm lấy 1 bản ghi nếu khôgn lấy được thì trả về null
    public CatModel getOneById(int id){
        CatModel objCat = null;
        String [] params = {String.valueOf(id)};
        Cursor c = db.rawQuery("SELECT id,name FROM tb_cat WHERE id = ?", params);
        if(c != null && c.getCount() == 1){
            objCat = new CatModel(); // khởi tạo đối tượng
            objCat.setId(c.getInt(0));
            objCat.setName(c.getString(1));
        }
        return objCat;
    }

    public boolean updateRow(CatModel objCat){
        //tạo đối tượng để truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("name",objCat.getName());
        //tạo đkien update
        String [] dieu_kien = {String.valueOf(objCat.getId())};
        // thực thi câu lện cập nhập
        long kq = db.update("tb_cat",v,"id = ?", dieu_kien);
        return kq > 0; // nếu update thành công thì kq > 0
    }

    public boolean deleteRow(CatModel objCat){
        //tạo đkien update
        String [] dieu_kien = {String.valueOf(objCat.getId())};
        // thực thi câu lệnh xoá
        long kq = db.delete("tb_cat","id = ?",dieu_kien);
        return kq > 0; // nếu update thành công thì kq > 0
    }
}
