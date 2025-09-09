package com.example.nes24_final.DTO;

public class PhanQuyen {
    private int hinh;
    private String tenQuyen;

    public PhanQuyen() {
    }

    public PhanQuyen(int hinh, String tenQuyen) {
        this.hinh = hinh;
        this.tenQuyen = tenQuyen;
    }

    public int getHinh() {
        return hinh;
    }

    public void setHinh(int hinh) {
        this.hinh = hinh;
    }

    public String getTenQuyen() {
        return tenQuyen;
    }

    public void setTenQuyen(String tenQuyen) {
        this.tenQuyen = tenQuyen;
    }
}
