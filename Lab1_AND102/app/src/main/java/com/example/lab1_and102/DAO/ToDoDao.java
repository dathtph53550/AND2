package com.example.lab1_and102.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.lab1_and102.DTO.ToDo;
import com.example.lab1_and102.DbHelper.MyDbHelper;

import java.util.ArrayList;

public class ToDoDao {
    private final MyDbHelper dbHelper;
    String TAG = "zzzzzzzzzzz";

    public ToDoDao(Context context){
        dbHelper = new MyDbHelper(context);
    }

    public ArrayList<ToDo> getListTodo(){
        //tao mot danh sach de add du lieu
        ArrayList<ToDo> list = new ArrayList<>();
        SQLiteDatabase database = dbHelper.getReadableDatabase();
        //db bat dau chay
        database.beginTransaction();
        try {
            //tao cau lenh truy van
            Cursor cursor = database.rawQuery("SELECT * FROM TODO", null);
            if (cursor.getCount() > 0){
                cursor.moveToFirst();
                do {
                    list.add(new ToDo(cursor.getInt(0),
                            cursor.getString(1),
                            cursor.getString(2),
                            cursor.getString(3),
                            cursor.getString(4),
                            cursor.getInt(5)));
                }while (cursor.moveToNext());
                //db da chay thanh cong
                database.setTransactionSuccessful();
            }

        }catch (Exception e){
            Log.e(TAG, "getListTodo: " + e );
        }finally {
            //ket thuc lenh chay
            database.endTransaction();
        }
        return list;
    }



    public boolean addToDo(ToDo toDo){
        SQLiteDatabase database = dbHelper.getWritableDatabase();
        database.beginTransaction();
        //
        ContentValues contentValues = new ContentValues();
        contentValues.put("TITLE",toDo.getTitle());
        contentValues.put("CONTENT",toDo.getContent());
        contentValues.put("DATE",toDo.getDate());
        contentValues.put("TYPE",toDo.getType());
        contentValues.put("STATUS",toDo.getStatus());
        long check = database.insert("TODO",null,contentValues);
        return check != -1;
    }

    public boolean updateRow (ToDo toDo){
        SQLiteDatabase database = dbHelper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("TITLE",toDo.getTitle());
        v.put("CONTENT",toDo.getContent());
        v.put("DATE",toDo.getDate());
        v.put("TYPE",toDo.getType());
        v.put("STATUS",toDo.getStatus());
        String [] dieu_kien = {toDo.getTitle(),toDo.getContent(),toDo.getDate(),toDo.getType(),String.valueOf(toDo.getStatus())};
        long kq = database.update("TODO",v,"TITLE = ?",dieu_kien);
        return kq > 0;
    }

}
