package com.example.nes24_final.DTO;

public class ThongTin {

    private int id;
    private String Username;
    private String Email;
    private String Matkhau;
    private int VaiTro;
    private String ChieuCao;
    private String CanNang;
    private String GioiTinh;
    private String BMI;

    public ThongTin(int id, String username, String email,  String chieuCao, String canNang, String gioiTinh) {
        this.id = id;
        Username = username;
        Email = email;
        ChieuCao = chieuCao;
        CanNang = canNang;
        GioiTinh = gioiTinh;
    }

    public ThongTin(int id, String username, String email, String matkhau, int vaiTro, String chieuCao, String canNang, String gioiTinh, String BMI) {
        this.id = id;
        Username = username;
        Email = email;
        Matkhau = matkhau;
        VaiTro = vaiTro;
        ChieuCao = chieuCao;
        CanNang = canNang;
        GioiTinh = gioiTinh;
        this.BMI = BMI;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ThongTin(String username, String email, String matkhau, int vaiTro, String chieuCao, String canNang, String gioiTinh, String BMI) {
        Username = username;
        Email = email;
        Matkhau = matkhau;
        VaiTro = vaiTro;
        ChieuCao = chieuCao;
        CanNang = canNang;
        GioiTinh = gioiTinh;
        this.BMI = BMI;
    }

    public ThongTin(String chieuCao, String canNang, String gioiTinh) {
        ChieuCao = chieuCao;
        CanNang = canNang;
        GioiTinh = gioiTinh;
    }

    public ThongTin() {
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String username) {
        Username = username;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getMatkhau() {
        return Matkhau;
    }

    public void setMatkhau(String matkhau) {
        Matkhau = matkhau;
    }

    public int getVaiTro() {
        return VaiTro;
    }

    public void setVaiTro(int vaiTro) {
        VaiTro = vaiTro;
    }

    public String getChieuCao() {
        return ChieuCao;
    }

    public void setChieuCao(String chieuCao) {
        ChieuCao = chieuCao;
    }

    public String getCanNang() {
        return CanNang;
    }

    public void setCanNang(String canNang) {
        CanNang = canNang;
    }

    public String getGioiTinh() {
        return GioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        GioiTinh = gioiTinh;
    }

    public String getBMI() {
        return BMI;
    }

    public void setBMI(String BMI) {
        this.BMI = BMI;
    }

    public interface OnDataPass {
        void onDataPass(String data);
    }
}
