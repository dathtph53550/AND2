package com.example.duanmau.DTO;

public class NguoiDung {
    private int maND;
    private String tenND;
    private String SDT;
    private String diaChi;
    private String tenDangNhap;
    private String matKhau;
    private int role;

    public NguoiDung(int maND, String tenND, String SDT, String diaChi, String tenDangNhap, String matKhau, int role) {
        this.maND = maND;
        this.tenND = tenND;
        this.SDT = SDT;
        this.diaChi = diaChi;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.role = role;
    }

    public NguoiDung(String tenND, String SDT, String diaChi, String tenDangNhap, String matKhau) {
        this.tenND = tenND;
        this.SDT = SDT;
        this.diaChi = diaChi;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
    }

    public NguoiDung() {
    }

    public int getMaND() {
        return maND;
    }

    public void setMaND(int maND) {
        this.maND = maND;
    }

    public String getTenND() {
        return tenND;
    }

    public void setTenND(String tenND) {
        this.tenND = tenND;
    }

    public String getSDT() {
        return SDT;
    }

    public void setSDT(String SDT) {
        this.SDT = SDT;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }
}
