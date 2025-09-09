package com.example.mob2041_hoangtiendat_ph53550.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {


    public DbHelper(Context context) {
        super(context, "THUVIEN", null, 4);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String dbThuThu = "CREATE TABLE THUTHU(" +
                "matt text primary key, " +
                "hoten text, " +
                "matkhau text, " +
                "loaitaikhoan text)";
        db.execSQL(dbThuThu);

        String dbThanhVien = "CREATE TABLE THANHVIEN(" +
                "matv integer primary key autoincrement, " +
                "hoten text, " +
                "namsinh text)";
        db.execSQL(dbThanhVien);

        String dbLoai = "CREATE TABLE LOAISACH(" +
                "maloai integer primary key autoincrement, " +
                "tenloai text)";
        db.execSQL(dbLoai);

        String dbSach = "CREATE TABLE SACH(" +
                "masach integer primary key autoincrement, " +
                "tensach text, " +
                "giathue integer, " +
                "maloai integer references LOAISACH(maloai))";
        db.execSQL(dbSach);

        String dbPhieuMuon = "CREATE TABLE PHIEUMUON(" +
                "mapm integer primary key autoincrement, " +
                "matv integer references THANHVIEN(matv), " +
                "matt text references THUTHU(matt), " +
                "masach integer references SACH(masach), " +
                "ngay text, " +
                "trasach integer, " +
                "tienthue integer)";
        db.execSQL(dbPhieuMuon);

        db.execSQL("INSERT INTO LOAISACH VALUES (1, 'Truyện Tranh'), (2, 'Tình cảm'), (3, 'Giáo Dục')");
        db.execSQL("INSERT INTO SACH VALUES (1, '28Tech', 2500, 1), (2, 'F8 FullStack', 1000, 1), (3, 'Dũng Lại', 2000, 3)");
        db.execSQL("INSERT INTO THUTHU VALUES('ThuThu1', 'Nguyễn Văn Admin', '123456', 'Admin'), ('ThuThu2', 'Hoàng Tiến Đạt', '123456', 'Thuthu')");
        db.execSQL("INSERT INTO THANHVIEN VALUES (1, 'Hoàng Anh Tuấn', '2005'), (2, 'Ngô Bá Khá', '2007')");

        //trả sach: 1:đã trả - 0:chưa trả
        db.execSQL("INSERT INTO PHIEUMUON VALUES (1,1,'ThuThu1', 1, '20/06/2024',1,2500), (2,2,'ThuThu2', 3 ,'20/06/2024', 0, 2000), (3,2,'ThuThu1',1,'20/06/2024',1,2000)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if(newVersion > oldVersion){
            db.execSQL("DROP TABLE IF EXISTS THUTHU");
            db.execSQL("DROP TABLE IF EXISTS THANHVIEN");
            db.execSQL("DROP TABLE IF EXISTS LOAISACH");
            db.execSQL("DROP TABLE IF EXISTS SACH");
            db.execSQL("DROP TABLE IF EXISTS PHIEUMUON");
            onCreate(db);
        }
    }
}
