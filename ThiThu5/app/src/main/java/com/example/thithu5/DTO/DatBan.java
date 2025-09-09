package com.example.thithu5.DTO;

public class DatBan {
    private int id;
    private int soBan;
    private String thoiGian;
    private String ghiChu;

    public DatBan(int id, int soBan, String thoiGian, String ghiChu) {
        this.id = id;
        this.soBan = soBan;
        this.thoiGian = thoiGian;
        this.ghiChu = ghiChu;
    }

    public DatBan() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSoBan() {
        return soBan;
    }

    public void setSoBan(int soBan) {
        this.soBan = soBan;
    }

    public String getThoiGian() {
        return thoiGian;
    }

    public void setThoiGian(String thoiGian) {
        this.thoiGian = thoiGian;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }
}
