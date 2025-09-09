package com.example.thithu2.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyDbHelper extends SQLiteOpenHelper {


    public MyDbHelper(Context context) {
        super(context, "tb_ds_thi", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String DanhSachThi = "CREATE TABLE DANHSACHTHI ( " +
                "ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "NGAYTHI TEXT," +
                "CA INTEGER DEFAULT (1)," +
                "PHONGTHI TEXT," +
                "TENMON TEXT)";
        db.execSQL(DanhSachThi);

        String insert = "INSERT INTO DANHSACHTHI VALUES " +
                "(1,'11/11/1111',2,'405','Android1')," +
                "(2,'12/11/111',3,'402','Android 2')";
        db.execSQL(insert);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if(newVersion > oldVersion){
            db.execSQL("DROP TABLE IF EXISTS DANHSACHTHI");
            onCreate(db);
        }
    }
}
