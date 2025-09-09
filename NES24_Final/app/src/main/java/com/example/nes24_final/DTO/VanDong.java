package com.example.nes24_final.DTO;

public class VanDong {
    int id;
    String NgayGio;
    String soBuocChan;
    int id_user;

    public VanDong() {
    }

    public VanDong(int id, String ngayGio, String soBuocChan, int id_user) {
        this.id = id;
        NgayGio = ngayGio;
        this.soBuocChan = soBuocChan;
        this.id_user = id_user;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNgayGio() {
        return NgayGio;
    }

    public void setNgayGio(String ngayGio) {
        NgayGio = ngayGio;
    }

    public String getSoBuocChan() {
        return soBuocChan;
    }

    public void setSoBuocChan(String soBuocChan) {
        this.soBuocChan = soBuocChan;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }
}
