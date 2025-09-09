package com.example.duanmau.DAO;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

import com.example.duanmau.DTO.ThuThuDTO;
import com.example.duanmau.DbHelper.MyDbHelper;

public class ThuThuDAO  {
    MyDbHelper myDbHelper;
    SQLiteDatabase db;
    Context context;
    String TAG = "zzzzzzzzzzz";

    public ThuThuDAO( Context context) {
        this.context = context;
        myDbHelper = new MyDbHelper(context);
        db = myDbHelper.getWritableDatabase();
    }
    public ThuThuDTO checklogin (String matt,String matkhau) {
        ThuThuDTO obj = null;
        String []dieukien = new String[] {matt,matkhau};
        Cursor c = db.rawQuery("SELECT * FROM ThuThu WHERE MaTT=? AND MatKhau=?", dieukien);
        Log.d(TAG,"onCreate : "+c);
        if (c!= null && c.getCount() == 1) { // Chú ý phải là getcout
            c.moveToFirst();
            obj = new ThuThuDTO(c.getString(0),c.getString(1),c.getString(2),c.getInt(3));
            c.close();
        }
        return obj;
    }
}
