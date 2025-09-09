package com.example.lab1_final.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.lab1_final.DTO.ToDo;

import java.util.ArrayList;

public class MyDbHelper extends SQLiteOpenHelper {
    public MyDbHelper(Context context){
        super(context,"TodoDatabase1",null,2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE TODO(ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "TITLE TEXT,CONTENT TEXT, DATE TEXT,TYPE TEXT, STATUS INTEGER)";
        db.execSQL(sql);
        //insert du lieu
        String data = "INSERT INTO TODO VALUES( 1 ,'Học Java','Java Cơ Bản','27/2/2023','Bình Thường', 1)," +
                "(2,'Học React Native','React Native Cơ Bản','24/3/2023','Khó', 0)," +
                "(3,'Học Kotlin','Kotlin Cơ Bản','1/4/2023','Dễ', 0)";
        db.execSQL(data);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if(oldVersion != newVersion){
            db.execSQL("DROP TABLE IF EXISTS TODO");
            onCreate(db);
        }
    }
}
