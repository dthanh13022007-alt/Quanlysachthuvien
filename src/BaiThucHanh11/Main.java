package BaiThucHanh11;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        // Cach 1: them 1 doi tuong Sach da tao san -> themSach(Sach)
        Sach sachSan = new SachGiaoKhoa("G0", 10, 10, 2023, 50, 4, "GiaoDuc", "moi");
        ds.themSach(sachSan);

        // Cach 2: nhap sach giao khoa -> themSach(..., String tinhTrang)
        System.out.print("Nhap so sach giao khoa: ");
        int n1 = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n1; i++) {
            System.out.println("--- Sach giao khoa " + (i + 1) + " ---");
            System.out.print("Ma sach: ");
            String ma = sc.nextLine();
            System.out.print("Ngay nhap (ngay): ");
            int ngay = Integer.parseInt(sc.nextLine());
            System.out.print("Ngay nhap (thang): ");
            int thang = Integer.parseInt(sc.nextLine());
            System.out.print("Ngay nhap (nam): ");
            int nam = Integer.parseInt(sc.nextLine());
            System.out.print("Don gia: ");
            double donGia = Double.parseDouble(sc.nextLine());
            System.out.print("So luong: ");
            int soLuong = Integer.parseInt(sc.nextLine());
            System.out.print("Nha xuat ban: ");
            String nxb = sc.nextLine();
            System.out.print("Tinh trang (moi/cu): ");
            String tinhTrang = sc.nextLine();
            ds.themSach(ma, ngay, thang, nam, donGia, soLuong, nxb, tinhTrang);
        }

        // Cach 3: nhap sach tham khao -> themSach(..., double thue)
        System.out.print("Nhap so sach tham khao: ");
        int n2 = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n2; i++) {
            System.out.println("--- Sach tham khao " + (i + 1) + " ---");
            System.out.print("Ma sach: ");
            String ma = sc.nextLine();
            System.out.print("Ngay nhap (ngay): ");
            int ngay = Integer.parseInt(sc.nextLine());
            System.out.print("Ngay nhap (thang): ");
            int thang = Integer.parseInt(sc.nextLine());
            System.out.print("Ngay nhap (nam): ");
            int nam = Integer.parseInt(sc.nextLine());
            System.out.print("Don gia: ");
            double donGia = Double.parseDouble(sc.nextLine());
            System.out.print("So luong: ");
            int soLuong = Integer.parseInt(sc.nextLine());
            System.out.print("Nha xuat ban: ");
            String nxb = sc.nextLine();
            System.out.print("Thue: ");
            double thue = Double.parseDouble(sc.nextLine());
            ds.themSach(ma, ngay, thang, nam, donGia, soLuong, nxb, thue);
        }

        System.out.println("===== DANH SACH SACH =====");
        ds.xuatDanhSach();
        System.out.println("Tong tien tat ca sach: " + ds.tongTien());
    }
}
