package com.example.nes24_final.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.nes24_final.DTO.CongViec;
import com.example.nes24_final.DTO.TuVan;
import com.example.nes24_final.DbHelper.MyDbHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TuVanDAO {

    MyDbHelper dbHelper;
    SQLiteDatabase db;

    public TuVanDAO(Context context) {
        dbHelper = new MyDbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public ArrayList<TuVan> getList(int id){
        ArrayList<TuVan> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT tk.USERNAME, tv.NGAYVIET,tv.NOIDUNGHOI " +
                "FROM TAIKHOAN tk " +
                "JOIN TUVAN tv " +
                "ON tk.ID = tv.ID_USER WHERE IDCHUYENGIA = ?",new String[]{String.valueOf(id)});
        if(c != null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                String user = c.getString(0);
                String ngay = c.getString(1);
                String noiDung = c.getString(2);
                TuVan tv = new TuVan();
                tv.setUser(user);
                tv.setNgayGui(ngay);
                tv.setNoiDung(noiDung);
                list.add(tv);
            }while (c.moveToNext());
        }
        return  list;
    }

    public ArrayList<TuVan> getListThongBao(){
        ArrayList<TuVan> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT tk.USERNAME, tv.NGAYVIET,tv.NOIDUNGHOI,tv.IDCHUYENGIA " +
                "FROM TAIKHOAN tk " +
                "JOIN TUVAN tv " +
                "ON tk.ID = tv.ID_USER",null);
        if(c != null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                String user = c.getString(0);
                String ngay = c.getString(1);
                String noiDung = c.getString(2);
                int id_chuyengia = c.getInt(3);

                TuVan tv = new TuVan();
                tv.setUser(user);
                tv.setNgayGui(ngay);
                tv.setNoiDung(noiDung);
                tv.setIdChuyenGia(id_chuyengia);
                list.add(tv);
            }while (c.moveToNext());
        }
        return  list;
    }

    public ArrayList<TuVan> getListSapXep(int id){
        ArrayList<TuVan> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT tk.USERNAME, tv.NGAYVIET,tv.NOIDUNGHOI " +
                "FROM TAIKHOAN tk " +
                "JOIN TUVAN tv " +
                "ON tk.ID = tv.ID_USER WHERE IDCHUYENGIA = ? ORDER BY tv.NGAYVIET DESC",new String[]{String.valueOf(id)});
        if(c != null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                String user = c.getString(0);
                String ngay = c.getString(1);
                String noiDung = c.getString(2);
                TuVan tv = new TuVan();
                tv.setUser(user);
                tv.setNgayGui(ngay);
                tv.setNoiDung(noiDung);
                list.add(tv);
            }while (c.moveToNext());
        }
        return  list;
    }

    public ArrayList<TuVan> getListMoi(){
        ArrayList<TuVan> list = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM TUVAN",null);
        if(c != null && c.getCount()>0){
            // có dữ liệu thì mới thực hiện thêm vào danh sách
            c.moveToFirst(); // đưa con trỏ đọc dữ liệu về dòng đầu của bảng kết quả
            // dùng vòng lặp while để duyệt bang kết quả đưa dữ liệu vào listCat
            do{
                // biết thứ tự cột: id là 0, name là 1
                // xác định kiểu dữ liệu: id là số nguyen, name là chuỗi
                int id = c.getInt(0);
                int idNguoiHoi = c.getInt(1);
                int idChuyenGia = c.getInt(2);
                String noiDung = c.getString(3);
                String ngayViet = c.getString(4);
                int id_user = c.getInt(5);
                TuVan tv = new TuVan(id,idNguoiHoi,idChuyenGia,noiDung,ngayViet,id_user);
                list.add(tv);
            }while (c.moveToNext());
        }
        return  list;
    }

    public int addRow(TuVan tuVan){
        ContentValues v = new ContentValues();
        v.put("IDNGUOIHOI",tuVan.getIdNguoiGui());
        v.put("IDCHUYENGIA",tuVan.getIdChuyenGia());
        v.put("NGAYVIET",tuVan.getNgayGui());
        v.put("NOIDUNGHOI",tuVan.getNoiDung());
        v.put("ID_USER",tuVan.getIdNguoiGui());
        int kq = (int)db.insert("TUVAN",null,v);
        return kq;
    }

    public int getUserIdByEmail(String email) {
        Cursor cursor = db.query("TAIKHOAN", new String[] {"ID"}, "EMAIL=?", new String[] {email}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            int userId = cursor.getInt(0);
            cursor.close();
            return userId;
        }
        if (cursor != null) {
            cursor.close();
        }
        return -1;  // Trả về -1 nếu không tìm thấy người dùng
    }

    public int getIdChuyenGia(String vaitro) {
        // Truy vấn để lấy ID của chuyên gia dựa trên email
        Cursor cursor = db.query("TAIKHOAN", new String[]{"ID"}, "VAITRO=?", new String[]{vaitro}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int idChuyenGia = cursor.getInt(0);
            cursor.close();
            return idChuyenGia;
        }
        if (cursor != null) {
            cursor.close();
        }
        return -1;  // Trả về -1 nếu không tìm thấy chuyên gia
    }

    public int getRandomIdChuyenGia(String vaitro) {
        List<Integer> idsChuyenGia = new ArrayList<>();
        Cursor cursor = db.query("TAIKHOAN", new String[]{"ID"}, "VAITRO=?", new String[]{vaitro}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int idChuyenGia = cursor.getInt(0);
                idsChuyenGia.add(idChuyenGia);
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (!idsChuyenGia.isEmpty()) {
            Random random = new Random();
            int randomIndex = random.nextInt(idsChuyenGia.size());
            return idsChuyenGia.get(randomIndex);
        }

        return -1; // Trả về -1 nếu không tìm thấy chuyên gia nào
    }

    public int getIdByEmail(String emaill){
        int id = 1;
        Cursor c = db.rawQuery("SELECT ID FROM TAIKHOAN WHERE EMAIL = ?",new String[]{emaill});
        if(c != null && c.getCount() > 0){
            c.moveToFirst();
            do {
                id = c.getInt(0);
            }while (c.moveToNext());
        }
        return id;
    }

    public int getRandomIdChuyenGiaMoi(String vaiTro){
        List<Integer> idsChuyenGia = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT ID FROM TAIKHOAN WHERE VAITRO = ?",new String[]{vaiTro});
        if(c != null && c.getCount() > 0){
            c.moveToFirst();
            do {
                int id = c.getInt(0);
                idsChuyenGia.add(id);
            }while (c.moveToNext());
        }
        if(!idsChuyenGia.isEmpty()){
            Random random = new Random();
            int randomIndex = random.nextInt(idsChuyenGia.size());
            return idsChuyenGia.get(randomIndex);
        }
        return -1;
    }


}
