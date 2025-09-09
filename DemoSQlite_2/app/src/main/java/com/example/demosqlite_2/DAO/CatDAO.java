package com.example.demosqlite_2.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.demosqlite_2.DTO.CatDTO;
import com.example.demosqlite_2.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class CatDAO {
    MyDbHelper dbHelper;
    SQLiteDatabase db;
    public CatDAO(Context context){
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();// khởi tạo đối tượng db
    }
    // các hàm tương tác csdl: lấy 1 bản ghi, lấy nhiều bản ghi, thêm, sửa, xóa
    // hàm thêm
    public int AddRow(CatDTO objCat){
        ContentValues v = new ContentValues();
        v.put("name", objCat.getName() );
        int kq = (int) db.insert("tb_cat", null, v );
        return kq;
    }

    public ArrayList<CatDTO> getList(){
        ArrayList<CatDTO> listCat = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT id,name FROM tb_cat",null);
        if(c!=null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                int id = c.getInt(0); // cột id
                String name = c.getString(1); // cột name
                // Tạo đối tượng DTO
                CatDTO objCat = new CatDTO();
                objCat.setId( id );
                objCat.setName( name);
                // thêm objCat vào list
                listCat.add( objCat );
            }while (c.moveToNext());
        }

        return  listCat;
    }


    public CatDTO getOneById( int id){
        CatDTO objCat = null;
        String [] params = { String.valueOf( id ) };
        Cursor c = db.rawQuery("SELECT id, name FROM tb_cat WHERE id = ? ", params);
        if(c!=null && c.getCount() ==1){
            objCat = new CatDTO();// khởi tạo đối tượng
            objCat.setId(  c.getInt(0)  );
            objCat.setName( c.getString(1) );
        }
        return  objCat;
    }

    public boolean updateRow(CatDTO objCat){
        // tạo đối tượng truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("name", objCat.getName() );
        // tạo đk update
        String [] dieu_kien = { String.valueOf(  objCat.getId()  ) };
        // thực thi lệnh cập nhật
        long kq = db.update("tb_cat", v,"id = ?", dieu_kien );
        return kq > 0; // nếu update thành công thì kq >0
    }

    public boolean deleteRow (CatDTO objCat){
        // tạo đk update
        String [] dieu_kien = { String.valueOf(  objCat.getId()  ) };
        long kq = db.delete("tb_cat", "id = ?", dieu_kien );
        return kq>0;
    }

}
