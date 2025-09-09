package com.example.nes24_final.DTO;

public class TuVan {
    private int id;
    private String user;
    private String email;
    private int vaiTro;
    private int idNguoiGui;
    private int idChuyenGia;
    private String noiDung;
    private String ngayGui;
    private int idUser;

    public TuVan(int id, String user, String email, int vaiTro, int idNguoiGui, int idChuyenGia, String noiDung, String ngayGui, int idUser) {
        this.id = id;
        this.user = user;
        this.email = email;
        this.vaiTro = vaiTro;
        this.idNguoiGui = idNguoiGui;
        this.idChuyenGia = idChuyenGia;
        this.noiDung = noiDung;
        this.ngayGui = ngayGui;
        this.idUser = idUser;
    }

    public TuVan(int id,String user,String email,int idNguoiGui,int idChuyenGia,String ngayGui,String noiDung){
        this.id = id;
        this.user = user;
        this.email = email;
        this.idNguoiGui = idNguoiGui;
        this.idChuyenGia = idChuyenGia;
        this.noiDung = noiDung;
        this.ngayGui = ngayGui;
    }

    public TuVan(int id,int idNguoiGui, int idChuyenGia, String noiDung, String ngayGui, int idUser) {
        this.id = id;
        this.idNguoiGui = idNguoiGui;
        this.idChuyenGia = idChuyenGia;
        this.noiDung = noiDung;
        this.ngayGui = ngayGui;
        this.idUser = idUser;
    }

    public TuVan() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getVaiTro() {
        return vaiTro;
    }

    public void setVaiTro(int vaiTro) {
        this.vaiTro = vaiTro;
    }

    public int getIdNguoiGui() {
        return idNguoiGui;
    }

    public void setIdNguoiGui(int idNguoiGui) {
        this.idNguoiGui = idNguoiGui;
    }

    public int getIdChuyenGia() {
        return idChuyenGia;
    }

    public void setIdChuyenGia(int idChuyenGia) {
        this.idChuyenGia = idChuyenGia;
    }

    public String getNoiDung() {
        return noiDung;
    }

    public void setNoiDung(String noiDung) {
        this.noiDung = noiDung;
    }

    public String getNgayGui() {
        return ngayGui;
    }

    public void setNgayGui(String ngayGui) {
        this.ngayGui = ngayGui;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }
}
