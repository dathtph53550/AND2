package com.example.baitaptab_ph53550.DTO;

public class TheLoai {
    private int id;
    private String TenTheLoai;

    public TheLoai(int id, String tenTheLoai) {
        this.id = id;
        TenTheLoai = tenTheLoai;
    }

    public TheLoai() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenTheLoai() {
        return TenTheLoai;
    }

    public void setTenTheLoai(String tenTheLoai) {
        TenTheLoai = tenTheLoai;
    }
}
