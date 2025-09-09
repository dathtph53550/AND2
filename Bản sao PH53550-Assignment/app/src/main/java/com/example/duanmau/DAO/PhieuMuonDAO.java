package com.example.duanmau.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.duanmau.DTO.PhieuMuonDTO;
import com.example.duanmau.DbHelper.MyDbHelper;

import java.util.ArrayList;
import java.util.List;

public class PhieuMuonDAO {
    MyDbHelper myDbHelper;
    SQLiteDatabase dbphieumuon;

    public PhieuMuonDAO(Context context) {
        myDbHelper = new MyDbHelper(context);
        dbphieumuon = myDbHelper.getWritableDatabase();
    }

    public List<PhieuMuonDTO> getAllPhieuMuon() {
        String dl = "SELECT * FROM PhieuMuon";
        List<PhieuMuonDTO> listPhieuMuon = getDate(dl);

        return listPhieuMuon;
    }

    public int AddRowPhieuMuon(PhieuMuonDTO phieuMuonDTO) {
        ContentValues values = new ContentValues();
        values.put("MaPhieuMuon", phieuMuonDTO.getMaPhieuMuon());
        values.put("NgayThue", phieuMuonDTO.getNgayThue());
        values.put("TienThue", phieuMuonDTO.getTienThue());
        values.put("TraSach", phieuMuonDTO.getTraSach());
        values.put("MaThanhVien", phieuMuonDTO.getMaThanhVien());
        values.put("MaSach", phieuMuonDTO.getMaSach());
        values.put("MaThuThu", phieuMuonDTO.getMaThuThu());

        int check = (int) dbphieumuon.insert("PhieuMuon", null, values);
        return check;
    }

    public int DeleteRow(String id) {
        int check = dbphieumuon.delete("PhieuMuon", "MaPhieuMuon=?", new String[]{String.valueOf(id)});
        return check;
    }

    public int UpdateRow(PhieuMuonDTO phieuMuonDTO) {
        ContentValues v = new ContentValues();
        v.put("MaPhieuMuon", phieuMuonDTO.getMaPhieuMuon());
        v.put("NgayThue", phieuMuonDTO.getNgayThue());
        v.put("TienThue", phieuMuonDTO.getTienThue());
        v.put("TraSach", phieuMuonDTO.getTraSach());
        v.put("MaThanhVien", phieuMuonDTO.getMaThanhVien());
        v.put("MaSach", phieuMuonDTO.getMaSach());
        v.put("MaThuThu", phieuMuonDTO.getMaThuThu());
        int check = dbphieumuon.update("PhieuMuon", v, "MaPhieuMuon=?", new String[]{phieuMuonDTO.getMaPhieuMuon()});
        return check;
    }

    public List<PhieuMuonDTO> getDate(String dl, String... Arays) {
        ArrayList<PhieuMuonDTO> listPhieuMuon = new ArrayList<>();
        Cursor cursor = dbphieumuon.rawQuery(dl, Arays);
        if (cursor != null && cursor.getCount() > 0) {
            cursor.moveToFirst();
            do {
                PhieuMuonDTO phieuMuonDTO = new PhieuMuonDTO();
                phieuMuonDTO.setMaPhieuMuon(cursor.getString(0));
                phieuMuonDTO.setNgayThue(cursor.getString(1));
                phieuMuonDTO.setTienThue(cursor.getInt(2));
                phieuMuonDTO.setTraSach(cursor.getString(3));
                phieuMuonDTO.setMaThanhVien(cursor.getInt(4));
                phieuMuonDTO.setMaSach(cursor.getInt(5));
                phieuMuonDTO.setMaThuThu(cursor.getInt(6));
                listPhieuMuon.add(phieuMuonDTO);
            } while (cursor.moveToNext());
        }

        return listPhieuMuon;
    }

    public PhieuMuonDTO getID(String id) {
        String dl = "SELECT * FROM PhieuMuon WHERE MaPhieuMuon = ?";
        List<PhieuMuonDTO> list = getDate(dl, id);
        return list.get(0);
    }
}
