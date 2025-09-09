package com.example.thithu2_thayson.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyDbHelper extends SQLiteOpenHelper {

    public MyDbHelper(Context context) {
        super(context, "tb_ds_thi", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String DanhSachThi = "CREATE TABLE DanhSachThi ( " +
                "ID INTEGER PRIMARY KEY AUTOINCREMENT,"   +
                "NgayThi  TEXT, " +
                "Ca       INTEGER DEFAULT (1), " +
                "PhongThi TEXT, " +
                "TenMon   TEXT )";
        db.execSQL(DanhSachThi);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if(newVersion > oldVersion){
            db.execSQL("DROP TABLE IF EXISTS DanhSachThi");
            onCreate(db);
        }
    }
}
