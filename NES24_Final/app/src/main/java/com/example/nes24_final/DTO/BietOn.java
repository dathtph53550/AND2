package com.example.nes24_final.DTO;

public class BietOn {
    int id;
    String ngayGio;
    String noiDung;
    int id_user;

    public BietOn(int id, String ngayGio, String noiDung, int id_user) {
        this.id = id;
        this.ngayGio = ngayGio;
        this.noiDung = noiDung;
        this.id_user = id_user;
    }

    public BietOn() {
    }



    public String getNgayGio() {
        return ngayGio;
    }

    public void setNgayGio(String ngayGio) {
        this.ngayGio = ngayGio;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }
}
