package com.example.baitaptab_ph53550.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.baitaptab_ph53550.DTO.TheLoai;

import java.util.ArrayList;

public class MyDbHelper extends SQLiteOpenHelper {

    Context context;
    ArrayList<TheLoai> list;
    public MyDbHelper(Context context){
        super(context,"QLTheLoai",null,3);

    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE THELOAI(ID INTEGER PRIMARY KEY AUTOINCREMENT,TENTHELOAI TEXT)";
        db.execSQL(sql);




    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if(oldVersion != newVersion){
            db.execSQL("DROP TABLE IF EXISTS THELOAI");
            onCreate(db);
        }
    }
}
