package com.example.thithu2_thayson.DTO;

public class DanhSach {
    private int id;
    private String ngayThi;
    private int caThi;
    private String phongThi;
    private String tenMon;

    public DanhSach(int id, String ngayThi, int caThi, String phongThi, String tenMon) {
        this.id = id;
        this.ngayThi = ngayThi;
        this.caThi = caThi;
        this.phongThi = phongThi;
        this.tenMon = tenMon;
    }

    public DanhSach() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNgayThi() {
        return ngayThi;
    }

    public void setNgayThi(String ngayThi) {
        this.ngayThi = ngayThi;
    }

    public int getCaThi() {
        return caThi;
    }

    public void setCaThi(int caThi) {
        this.caThi = caThi;
    }

    public String getPhongThi() {
        return phongThi;
    }

    public void setPhongThi(String phongThi) {
        this.phongThi = phongThi;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }
}
