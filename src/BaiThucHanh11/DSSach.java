package BaiThucHanh11;

import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    // Them moi
    public void themSach(Sach s) {
        danhSach.add(s);
    }

    // Nap chong 1: them sach tham khao tu thong tin co ban + thue
    public void themSach(String maSach, int ngay, int thang, int nam,
            double donGia, int soLuong, String nhaXuatBan, double thue) {
        danhSach.add(new SachThamKhao(maSach, ngay, thang, nam,
                donGia, soLuong, nhaXuatBan, thue));
    }

    // Nap chong 2: them sach giao khoa tu thong tin co ban + tinh trang
    public void themSach(String maSach, int ngay, int thang, int nam,
            double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        danhSach.add(new SachGiaoKhoa(maSach, ngay, thang, nam,
                donGia, soLuong, nhaXuatBan, tinhTrang));
    }

    // Tong tien tat ca sach (da hinh: tu goi ham cua lop con)
    public double tongTien() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    // Xoa theo ma, tra ve true neu xoa duoc
    public boolean xoaSach(String maSach) {
        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).maSach.equalsIgnoreCase(maSach)) {
                danhSach.remove(i);
                return true;
            }
        }
        return false;
    }

    // Cap nhat so luong theo ma, tra ve true neu tim thay
    public boolean capNhatSoLuong(String maSach, int soLuongMoi) {
        for (Sach s : danhSach) {
            if (s.maSach.equalsIgnoreCase(maSach)) {
                s.soLuong = soLuongMoi;
                return true;
            }
        }
        return false;
    }

    // Thong ke theo loai sach (giao khoa, tham khao)
    public void thongKe() {
        int demGiaoKhoa = 0, demThamKhao = 0;
        double tongGiaoKhoa = 0, tongThamKhao = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                demGiaoKhoa++;
                tongGiaoKhoa += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                demThamKhao++;
                tongThamKhao += s.tinhThanhTien();
            }
        }
        System.out.println("Sach giao khoa: " + demGiaoKhoa + " cuon, tong tien " + tongGiaoKhoa);
        System.out.println("Sach tham khao: " + demThamKhao + " cuon, tong tien " + tongThamKhao);
    }

    public void xuatDanhSach() {
        for (Sach s : danhSach) {
            s.xuat();
        }
    }
}
