package com.example.thithu6.DTO;

public class NhanSu {
    private String manv;
    private String hoTen;
    private int tuoi;

    public NhanSu(String manv, String hoTen, int tuoi) {
        this.manv = manv;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
    }

    public NhanSu() {
    }

    public String getManv() {
        return manv;
    }

    public void setManv(String manv) {
        this.manv = manv;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }
}
