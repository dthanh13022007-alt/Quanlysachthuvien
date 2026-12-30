package BaiTapCuoiKi;

import java.time.Year;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieuDe;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String tieuDe, int namXuatBan,
            double donGia, int soLuong, String nhaXuatBan) {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong!");
        }
        if (maSach.contains(";")) {
            throw new IllegalArgumentException("Ma sach khong duoc chua dau ';'!");
        }
        this.maSach = maSach.trim();
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        if (tieuDe == null || tieuDe.trim().isEmpty()) {
            throw new IllegalArgumentException("Tieu de khong duoc de trong!");
        }
        if (tieuDe.contains(";")) {
            throw new IllegalArgumentException("Tieu de khong duoc chua dau ';'!");
        }
        this.tieuDe = tieuDe.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException(
                    "Nam xuat ban khong hop le (1 - " + namHienTai + "): " + namXuatBan);
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (!Double.isFinite(donGia) || donGia < 0) {
            throw new IllegalArgumentException("Don gia khong hop le (phai la so >= 0): " + donGia);
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am: " + soLuong);
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc de trong!");
        }
        if (nhaXuatBan.contains(";")) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc chua dau ';'!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    // Dinh dang chung de ghi vao file SACH.TXT (phan cach bang dau ';')
    public String toFileString() {
        return maSach + ";" + tieuDe + ";" + namXuatBan + ";"
                + donGia + ";" + soLuong + ";" + nhaXuatBan;
    }

    @Override
    public String toString() {
        return "Ma sach: " + maSach
                + " | Tieu de: " + tieuDe
                + " | Nam XB: " + namXuatBan
                + " | Don gia: " + String.format("%,.0f", donGia)
                + " | So luong: " + soLuong
                + " | NXB: " + nhaXuatBan;
    }
}
