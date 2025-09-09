package com.example.thithu3_thayson.DTO;

public class DiemDanh {
    private int id;
    private String ma;
    private String hoTen;
    private String email;
    private int tong_Vang;

    public DiemDanh(int id, String ma, String hoTen, String email, int tong_Vang) {
        this.id = id;
        this.ma = ma;
        this.hoTen = hoTen;
        this.email = email;
        this.tong_Vang = tong_Vang;
    }

    public DiemDanh() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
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

    public int getTong_Vang() {
        return tong_Vang;
    }

    public void setTong_Vang(int tong_Vang) {
        this.tong_Vang = tong_Vang;
    }
}
