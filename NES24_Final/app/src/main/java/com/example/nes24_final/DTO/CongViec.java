package com.example.nes24_final.DTO;

public class CongViec {
    private int id;
    private String ngayThang;
    private String tenCongViec;
    private int trangThai;
    private String email;

    public CongViec(int id, String ngayThang, String tenCongViec, int trangThai, String email) {
        this.id = id;
        this.ngayThang = ngayThang;
        this.tenCongViec = tenCongViec;
        this.trangThai = trangThai;
        this.email = email;
    }

    public CongViec() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNgayThang() {
        return ngayThang;
    }

    public void setNgayThang(String ngayThang) {
        this.ngayThang = ngayThang;
    }

    public String getTenCongViec() {
        return tenCongViec;
    }

    public void setTenCongViec(String tenCongViec) {
        this.tenCongViec = tenCongViec;
    }

    public int getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(int trangThai) {
        this.trangThai = trangThai;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
