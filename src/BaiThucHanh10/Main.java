package BaiThucHanh10;

public class Main {
    public static void main(String[] args) {
        DSSach ds = new DSSach();

        // Them moi
        ds.themSach(new SachGiaoKhoa("G1", 1, 2, 2024, 100, 3, "KimDong", "moi"));
        ds.themSach(new SachGiaoKhoa("G2", 5, 6, 2024, 80, 2, "GiaoDuc", "cu"));
        ds.themSach(new SachThamKhao("T1", 3, 4, 2025, 200, 2, "KimDong", 10));

        System.out.println("===== DANH SACH =====");
        ds.xuatDanhSach();

        System.out.println("===== THONG KE THEO LOAI =====");
        ds.thongKe();

        // Cap nhat
        ds.capNhatSoLuong("T1", 5);
        System.out.println("===== SAU KHI CAP NHAT SO LUONG T1 = 5 =====");
        ds.thongKe();

        // Xoa
        ds.xoaSach("G2");
        System.out.println("===== SAU KHI XOA G2 =====");
        ds.xuatDanhSach();
        ds.thongKe();
    }
}
