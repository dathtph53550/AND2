package com.example.duanmau.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyDbHelper extends SQLiteOpenHelper {

    Context context;

    static String DB_NAME = "quanly";
    static int DB_VERSION = 11;

    public MyDbHelper(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        String tb_thuthu = "CREATE TABLE ThuThu (MaTT    TEXT    PRIMARY KEY,MatKhau TEXT    NOT NULL, HoTen   TEXT    NOT NULL,Quyen   INTEGER NOT NULL);";
        db.execSQL(tb_thuthu);
        String tb_thanhvien = "CREATE TABLE ThanhVien (\n" +
                "    MaThanhVien INTEGER,\n" +
                "    HoTenTV     TEXT    NOT NULL,\n" +
                "    NamSinh     TEXT    NOT NULL\n" +
                ");\n";
        db.execSQL(tb_thanhvien);
        String tb_loaisach = "CREATE TABLE LoaiSach (\n" +
                "    MaLoaiSach  INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "    TenLoaiSach         NOT NULL\n" +
                ");\n";
        db.execSQL(tb_loaisach);
        String tb_sach =  "CREATE TABLE Sach (\n" +
                "    MaSach     INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "    TenSach    TEXT    UNIQUE,\n" +
                "    GiaThue    INTEGER UNIQUE,\n" +
                "    MaLoaiSach     REFERENCES LoaiSach (MaLoaiSach) \n" +
                ");\n";
        db.execSQL(tb_sach);
        String tb_phieumuon = "CREATE TABLE PhieuMuon (\n" +
                "    MaPhieuMuon TEXT    PRIMARY KEY,\n" +
                "    NgayThue    TEXT    NOT NULL,\n" +
                "    TienThue    INTEGER NOT NULL,\n" +
                "    TraSach     TEXT    NOT NULL,\n" +
                "    MaThanhVien INTEGER REFERENCES ThanhVien (MaThanhVien),\n" +
                "    MaSach      INTEGER REFERENCES Sach (MaSach),\n" +
                "    MaThuThu    TEXT    REFERENCES ThuThu (MaTT) \n" +
                ");\n";
        db.execSQL(tb_phieumuon);
        String sql_insert_thuthu = "INSERT INTO ThuThu VALUES ('tt04', '123', 'Nguyen Van A', 0)";
        db.execSQL(sql_insert_thuthu);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (newVersion>oldVersion) {
            db.execSQL("drop table if exists ThuThu");
            db.execSQL("drop table if exists ThanhVien");
            db.execSQL("drop table if exists Sach");
            db.execSQL("drop table if exists LoaiSach");
            db.execSQL("drop table if exists PhieuMuon");
            onCreate( db );
        }

    }
}
