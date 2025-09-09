package com.example.thithu5.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyDbHelper extends SQLiteOpenHelper {


    public MyDbHelper(Context context) {
        super(context, "tb_datban", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String DATBAN = "CREATE TABLE DATBAN( ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "SOBAN INTEGER, " +
                "THOIGIAN TEXT," +
                "GHICHU TEXT)";
        db.execSQL(DATBAN);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS DATBAN");
        onCreate(db);
    }
}
