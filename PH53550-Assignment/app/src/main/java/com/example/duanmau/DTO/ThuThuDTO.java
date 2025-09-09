package com.example.duanmau.DTO;

public class ThuThuDTO {
    String matt,matkhau,hoTen;
    int quyen;

    public ThuThuDTO(String matt, String matkhau, String hoTen, int quyen) {
        this.matt = matt;
        this.matkhau = matkhau;
        this.hoTen = hoTen;
        this.quyen = quyen;
    }

    public String getMatt() {
        return matt;
    }

    public void setMatt(String matt) {
        this.matt = matt;
    }

    public String getMatkhau() {
        return matkhau;
    }

    public void setMatkhau(String matkhau) {
        this.matkhau = matkhau;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getQuyen() {
        return quyen;
    }

    public void setQuyen(int quyen) {
        this.quyen = quyen;
    }
}
