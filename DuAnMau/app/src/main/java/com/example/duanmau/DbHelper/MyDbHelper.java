package com.example.duanmau.DbHelper;

import android.animation.FloatArrayEvaluator;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class MyDbHelper extends SQLiteOpenHelper {

    public MyDbHelper (Context context){
        super(context,"QUANLYTHUVIEN",null,2);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        //tao bang Loai Sach
        //--------------------------------------------LOAI SACH-------------------------------------------//
        String LOAISACH = "CREATE TABLE LOAISACH(" +
                "MALOAI INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "TENLOAI TEXT)";
        db.execSQL(LOAISACH);

        db.execSQL("INSERT INTO LOAISACH VALUES " +
                "(1,'Thiếu Nhi')," +
                "(2,'Tình Cảm')," +
                "(3,'Hành Động')");




        //--------------------------------------------- SACH ------------------------------------//
        String SACH = "CREATE TABLE SACH(" +
                "MASACH INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "TENSACH TEXT, " +
                "TACGIA TEXT," +
                "GIABAN INTEGER, " +
                "MALOAI INTEGER REFERENCES LOAISACH(MALOAI))";
        db.execSQL(SACH);

        db.execSQL("INSERT INTO SACH VALUES " +
                "(1,'Kể cho em nghe','Nguyễn Nhật Ánh',15000,1)," +
                "(2,'Trạng Quỳnh','Kim Đồng',5000,1)");







        //--------------------------------------- NGUOIDUNG -----------------------------------------------//
        String NGUOIDUNG = "CREATE TABLE NGUOIDUNG(" +
                "MANGUOIDUNG INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "TENNGUOIDUNG TEXT, " +
                "SODIENTHOAI TEXT," +
                "DIACHI TEXT," +
                "TENDANGNHAP TEXT," +
                "MATKHAU TEXT," +
                "ROLE INTEGER)";
        db.execSQL(NGUOIDUNG);

        db.execSQL("INSERT INTO NGUOIDUNG VALUES " +
                "(1,'Hoàng Tiến Đạt','097965383','Số 28 Ngõ 33 Phan Văn Trường','dathtph53550','123',1)," +
                "(2,'Nguyễn Việt Hùng','0944757079','Cầu Giấy,Hà Nội','viethung1','123',2)," +
                "(3,'Hoàng Nhật Long','0969846200','Hưng Yên','hungyen1','123',3)");




        //----------------------------------------PHIEUMUON --------------------------------------------------//
        String PHIEUMUON = "CREATE TABLE PHIEUMUON(" +
                "MAPHIEUMUON INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "NGAYMUON TEXT," +
                "NGAYTRA TEXT," +
                "MANGUOIDUNG INTEGER REFERENCES NGUOIDUNG(MANGUOIDUNG))";
        db.execSQL(PHIEUMUON);

        db.execSQL("INSERT INTO PHIEUMUON VALUES " +
                "(1,'20/11/2024','24/11/2024',1)");



        //-------------------------------------CHITIETPHIEUMUON----------------------------------------------//
        String CHITIETPHIEUMUON = "CREATE TABLE CHITIETPHIEUMUON(" +
                "MACHITIETPHIEUMUON INTEGER PRIMARY KEY AUTOINCREMENT," +
                "MAPHIEUMUON INTEGER  REFERENCES PHIEUMUON(MAPHIEUMUON)," +
                "MASACH INTEGER  REFERENCES SACH(MASACH)," +
                "SOLUONG INTEGER)";
        db.execSQL(CHITIETPHIEUMUON);

        db.execSQL("INSERT INTO CHITIETPHIEUMUON VALUES" +
                "(1,1,1,2)," +
                "(2,1,2,1)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if(newVersion > oldVersion){
            db.execSQL("DROP TABLE IF EXISTS LOAISACH");
            db.execSQL("DROP TABLE IF EXISTS SACH");
            db.execSQL("DROP TABLE IF EXISTS NGUOIDUNG");
            db.execSQL("DROP TABLE IF EXISTS PHIEUMUON");
            db.execSQL("DROP TABLE IF EXISTS CHITIETPHIEUMUON");
            onCreate(db);
        }
    }
}
