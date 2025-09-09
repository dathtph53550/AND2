package com.example.mob2041_hoangtiendat_ph53550.DAO;

import static android.content.Context.MODE_PRIVATE;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.mob2041_hoangtiendat_ph53550.DbHelper.DbHelper;
import com.example.mob2041_hoangtiendat_ph53550.Models.ThuThu;

public class ThuThuDAO {
    DbHelper dbHelper;
    SharedPreferences sharedPreferences;

    public ThuThuDAO(Context context) {

        dbHelper = new DbHelper(context);
        sharedPreferences = context.getSharedPreferences("THONGTIN", MODE_PRIVATE);

    }

    //Đăng nhập
    public boolean checkDangNhap(String matt, String matkhau) {
        SQLiteDatabase sqLiteDatabase = dbHelper.getReadableDatabase();

        Cursor cursor = sqLiteDatabase.rawQuery("SELECT * FROM THUTHU WHERE matt = ? AND matkhau = ?", new String[]{matt, matkhau});
        if (cursor.getCount() != 0) {
            cursor.moveToFirst();
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("matt", cursor.getString(0));
            editor.putString("hoten", cursor.getString(1));
            editor.putString("matkhau", cursor.getString(2));
            editor.putString("loaitaikhoa", cursor.getString(3));
            editor.commit();
            return true;
        } else {
            return false;
        }
    }

    

    public boolean capNhatMatKhau(String username, String oldPass, String newPass) {
        SQLiteDatabase sqLiteDatabase = dbHelper.getWritableDatabase();
        Cursor cursor = sqLiteDatabase.rawQuery("SELECT * FROM THUTHU WHERE matt = ? AND matkhau = ?", new String[]{username, oldPass});
        if (cursor.getCount() > 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("matkhau", newPass);
            long check = sqLiteDatabase.update("THUTHU", contentValues, "matt = ?", new String[]{username});
            if (check == -1) {
                return false;
            } else {
                return true;
            }
        }
        return false;
    }
    public boolean dangKyTaiKhoan(ThuThu thuThu){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("matt",thuThu.getMatt());
        v.put("hoten",thuThu.getHoten());
        v.put("matkhau",thuThu.getMatkhau());
        v.put("loaitaikhoan","Thuthu");
        long check = db.insert("THUTHU", null,v);
        return check != -1;
    }

}
