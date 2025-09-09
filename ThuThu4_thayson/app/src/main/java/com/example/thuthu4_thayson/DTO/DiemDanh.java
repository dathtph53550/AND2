package com.example.thuthu4_thayson.DTO;

public class DiemDanh {
    private int id;
    private String masv;
    private String hoTen;
    private String email;
    private int tongVang;

    public DiemDanh(int id, String masv, String hoTen, String email, int tongVang) {
        this.id = id;
        this.masv = masv;
        this.hoTen = hoTen;
        this.email = email;
        this.tongVang = tongVang;
    }

    public DiemDanh() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMasv() {
        return masv;
    }

    public void setMasv(String masv) {
        this.masv = masv;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getTongVang() {
        return tongVang;
    }

    public void setTongVang(int tongVang) {
        this.tongVang = tongVang;
    }
}
