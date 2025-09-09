package com.example.nes24_final.DbHelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class MyDbHelper extends SQLiteOpenHelper {

    public MyDbHelper(Context context){
        super(context,"NES24",null,20);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        //TAIKHOAN
        String TAIKHOAN = "CREATE TABLE TAIKHOAN ( " +
                "ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "USERNAME TEXT, " +
                "EMAIL    TEXT, " +
                "MATKHAU  TEXT, " +
                "VAITRO   INTEGER DEFAULT (0), " +
                "CHIEUCAO TEXT, " +
                "CANNANG  TEXT, " +
                "GIOITINH TEXT, " +
                "BMI      TEXT )";
        db.execSQL(TAIKHOAN);


        //BAIVIET
        String BAIVIET = "CREATE TABLE BAIVIET ( " +
                "ID         INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "NOIDUNG    TEXT, " +
                "NGAYGIOTAO TEXT, " +
                "ID_USER    INTEGER REFERENCES TAIKHOAN (ID) )";

        db.execSQL(BAIVIET);

        String themBaiViet = "INSERT INTO BAIVIET (NOIDUNG,NGAYGIOTAO,ID_USER) VALUES " +
                "('1.Biết Ơn \n" +
                "2.Biết Ơn \n" +
                "3.Biết Ơn \n" +
                "4.Biết Ơn \n" +
                "5.Biết Ơn','21/11/1999', 1)";
        db.execSQL(themBaiViet);

        String VANDONG = "CREATE TABLE VANDONG ( " +
                "ID             INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "NGAYGIOCAPNHAT TEXT, " +
                "SOBUOCCHAN     TEXT, " +
                "ID_USER        NUMERIC REFERENCES TAIKHOAN (ID) )";

        db.execSQL(VANDONG);


        String THOIGIANNGU = "CREATE TABLE THOIGIANNGU ( " +
                "ID             INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "NGAYGIOCAPNHAT TEXT, " +
                "BATDAU         TEXT, " +
                "KETTHUC        TEXT, " +
                "SOPHUTDANGU    TEXT, " +
                "ID_USER        INTEGER REFERENCES TAIKHOAN (ID) )";

        String AMNHAC = "CREATE TABLE AMNHAC ( " +
                "ID        INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "TIEUDE    TEXT, " +
                "NHOMLOAI  TEXT, " +
                "LINKVIDEO TEXT, " +
                "ID_USER   INTEGER REFERENCES THOIGIANNGU (ID) )";

        String TUVAN = "CREATE TABLE TUVAN ( " +
                "ID          INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "IDNGUOIHOI  INTEGER, " +
                "IDCHUYENGIA INTEGER, " +
                "NOIDUNGHOI  TEXT, " +
                "NGAYVIET TEXT, " +
                "ID_USER     INTEGER REFERENCES TAIKHOAN (ID) )";



        String MUCTIEU = "CREATE TABLE MUCTIEU ( " +
                "ID          INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "CHUCNANG    TEXT, " +
                "MUCTIEU     TEXT, " +
                "DONVI       TEXT, " +
                "NGAYBATDAU  TEXT, " +
                "NGAYKETTHUC TEXT, " +
                "ID_USER     INTEGER REFERENCES TAIKHOAN (ID) )";

        String CONGVIEC = "CREATE TABLE CONGVIEC ( " +
                "ID          INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "NGAYTHANG   TEXT, " +
                "TENCONGVIEC TEXT, " +
                "TRANGTHAI   INTEGER DEFAULT (0), " +
                "EMAIL       TEXT    REFERENCES TAIKHOAN (EMAIL) )";

        db.execSQL(CONGVIEC);
        db.execSQL(THOIGIANNGU);
        db.execSQL(AMNHAC);
        db.execSQL(TUVAN);
        db.execSQL(MUCTIEU);






    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        if(i1>i){
            db.execSQL("DROP TABLE IF EXISTS TAIKHOAN");
            db.execSQL("DROP TABLE IF EXISTS BAIVIET");
            db.execSQL("DROP TABLE IF EXISTS VANDONG");
            db.execSQL("DROP TABLE IF EXISTS THOIGIANNGU");
            db.execSQL("DROP TABLE IF EXISTS AMNHAC");
            db.execSQL("DROP TABLE IF EXISTS TUVAN");
            db.execSQL("DROP TABLE IF EXISTS MUCTIEU");
            db.execSQL("DROP TABLE IF EXISTS CONGVIEC");
            onCreate(db);
        }

    }
}
