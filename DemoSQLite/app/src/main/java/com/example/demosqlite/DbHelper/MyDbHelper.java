package com.example.demosqlite.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;


public class MyDbHelper extends SQLiteOpenHelper {

    public MyDbHelper(Context context){
        super(context,"QLBH.db",null,1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // tao bang tb_cat
        String sql_cat = "CREATE TABLE tb_cat (  id   INTEGER PRIMARY KEY AUTOINCREMENT,  name TEXT    UNIQUE NOT NULL );";
        db.execSQL(sql_cat);

        // tao bang product
        String sql_product = "CREATE TABLE tb_product ( id     INTEGER PRIMARY KEY AUTOINCREMENT, name   TEXT    UNIQUE NOT NULL, price  INTEGER DEFAULT (0), id_cat INTEGER REFERENCES tb_cat (id) );\n";
        db.execSQL(sql_product);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        if(i1 > i){
            db.execSQL("DROP TABLE IF EXISTS tb_cat");
            db.execSQL("DROP TABLE IF EXISTS tb_product");
            onCreate(db);
        }
    }
}
