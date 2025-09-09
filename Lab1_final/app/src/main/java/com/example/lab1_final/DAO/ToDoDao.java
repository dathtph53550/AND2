package com.example.lab1_final.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.lab1_final.DTO.ToDo;
import com.example.lab1_final.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class ToDoDao {
    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public ToDoDao(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public int AddRow(ToDo toDo){
        ContentValues v = new ContentValues();
        v.put("TITLE", toDo.getTitle() );
        v.put("CONTENT", toDo.getContent() );
        v.put("DATE", toDo.getDate() );
        v.put("TYPE", toDo.getType() );
        v.put("STATUS", toDo.getStatus() );
        int kq = (int) db.insert("TODO", null, v );
        return kq;
    }

    public ArrayList<ToDo> getList(){
        ArrayList<ToDo> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM TODO",null);
        if(c != null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                int id = c.getInt(0); // cột id
                String title = c.getString(1); // cột name
                String content = c.getString(2);
                String date = c.getString(3);
                String type = c.getString(4);
                int status = c.getInt(5);
                ToDo toDo = new ToDo(String.valueOf(id),title,content,date,type,status);
                // Tạo đối tượng DTO
                // thêm objCat vào list
                list.add( toDo );
            }while (c.moveToNext());
        }
        return  list;
    }

    public boolean updateRow(ToDo toDo){
        // tạo đối tượng truyền dữ liệu vào bảng
        ContentValues v = new ContentValues();
        v.put("TITLE",toDo.getTitle());
        v.put("CONTENT",toDo.getContent());
        v.put("DATE",toDo.getDate());
        v.put("TYPE",toDo.getType());
        v.put("STATUS",toDo.getStatus());
        // tạo đk update
        String [] dieu_kien = {String.valueOf(toDo.getId())};
        // thực thi lệnh cập nhật
        long kq = db.update("TODO", v,"ID = ?", dieu_kien );
        return kq > 0; // nếu update thành công thì kq >0
    }




    public boolean deleteRow (ToDo toDo){
        // tạo đk update
        String [] dieu_kien = { String.valueOf(  toDo.getId()  ) };
        long kq = db.delete("TODO", "ID = ?", dieu_kien );
        return kq>0;
    }

    public boolean deleteToDo(int id){
        int row = db.delete("TODO","ID = ?", new String[]{String.valueOf(id)});
        return row != -1;
    }

    public boolean updateStatus(Integer id,boolean check){
        int statusValues = check ? 1 : 0;
        ContentValues v = new ContentValues();
        v.put("STATUS",statusValues);
        long row = db.update("TODO",v,"ID = ?",new String[]{String.valueOf(id)});
        return row != -1;
    }
}
