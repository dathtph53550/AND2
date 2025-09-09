package com.example.thuthu4_thayson.DbHelper;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyDbHelper extends SQLiteOpenHelper {


    public MyDbHelper(Context context) {
        super(context, "tb_diem_danh", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String DIEMDANH = "CREATE TABLE DIEMDANH(ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "MASV TEXT, " +
                "HOTEN TEXT, " +
                "EMAIL TEXT, " +
                "TONGVANG INTEGER)";
        db.execSQL(DIEMDANH);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if(newVersion > oldVersion){
            db.execSQL("DROP TABLE IF EXISTS DIEMDANH");
            onCreate(db);
        }
    }
}
