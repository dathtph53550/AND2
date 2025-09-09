package com.example.thithu6.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyDbHelper extends SQLiteOpenHelper {


    public MyDbHelper(Context context) {
        super(context, "tb_nhan_su", null, 3);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String NHANSU = "CREATE TABLE NHANSU(MANV TEXT PRIMARY KEY, " +
                "HOTEN TEXT, " +
                "TUOI INTEGER)";
        db.execSQL(NHANSU);

        String insert = ("INSERT INTO NHANSU VALUES " +
                "('PH53550','Hoàng Tiến Đạt', 14)," +
                "('PH12345','HAHAHA',19)," +
                "('PH34566','Trần Lả Lướt', 78);");
        db.execSQL(insert);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (newVersion > oldVersion){
            db.execSQL("DROP TABLE IF EXISTS NHANSU");
            onCreate(db);
        }
    }
}
