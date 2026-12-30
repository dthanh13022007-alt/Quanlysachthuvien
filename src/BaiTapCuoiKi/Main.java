package BaiTapCuoiKi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String TEN_FILE = "SACH.TXT";
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        DSSach ds = new DSSach();
        khoiTaoDuLieuMau(ds);

        int chon = -1;
        do {
            inMenu();
            try {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon) {
                    case 1:
                        themSachMoi(ds);
                        break;
                    case 2:
                        suaSachTheoMa(ds);
                        break;
                    case 3:
                        xoaSachTheoMa(ds);
                        break;
                    case 4:
                        timKiemSach(ds);
                        break;
                    case 5:
                        System.out.println("\n===== DANH SACH SACH =====");
                        ds.hienThiDanhSach();
                        break;
                    case 6:
                        System.out.println("\n===== THONG KE =====");
                        ds.thongKe();
                        break;
                    case 7:
                        System.out.println("Trung binh don gia sach tham khao: "
                                + String.format("%,.0f", ds.trungBinhDonGiaSTK()));
                        break;
                    case 8:
                        System.out.print("Nhap ten nha xuat ban can loc SGK: ");
                        String nxb = sc.nextLine();
                        ds.xuatSGKTheoNXB(nxb);
                        break;
                    case 9:
                        ds.ghiFile(TEN_FILE);
                        System.out.println("Da ghi du lieu vao file " + TEN_FILE);
                        break;
                    case 10:
                        ds.docFile(TEN_FILE);
                        break;
                    case 0:
                        System.out.println("Tam biet!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap dung dinh dang so!");
                chon = -1;
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        } while (chon != 0);
    }

    private static void inMenu() {
        System.out.println("\n===== QUAN LY THU VIEN =====");
        System.out.println("1. Them sach (SGK / STK)");
        System.out.println("2. Sua thong tin sach theo ma");
        System.out.println("3. Xoa sach theo ma");
        System.out.println("4. Tim kiem sach (theo ma / tieu de)");
        System.out.println("5. Hien thi danh sach sach");
        System.out.println("6. Thong ke tong tien tung loai & tat ca");
        System.out.println("7. Tinh trung binh don gia sach tham khao");
        System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
        System.out.println("9. Ghi du lieu vao file " + TEN_FILE);
        System.out.println("10. Doc du lieu tu file " + TEN_FILE);
        System.out.println("0. Thoat");
        System.out.print("Chon chuc nang: ");
    }

    private static void khoiTaoDuLieuMau(DSSach ds) {
        ds.themSach("SGK01", "Toan 10", 2023, 25000, 10, "Giao Duc", "moi");
        ds.themSach("SGK02", "Ngu Van 11", 2021, 20000, 5, "Giao Duc", "cu");
        ds.themSach("STK01", "Lap trinh Java", 2024, 120000, 4, "Tre", 15000.0);
        ds.themSach("STK02", "Cau truc du lieu", 2022, 100000, 3, "Bach Khoa", 10000.0);
    }

    private static void themSachMoi(DSSach ds) {
        System.out.print("Chon loai sach (1. Sach giao khoa, 2. Sach tham khao): ");
        int loai = Integer.parseInt(sc.nextLine().trim());
        if (loai != 1 && loai != 2) {
            throw new IllegalArgumentException("Loai sach chi duoc chon 1 hoac 2!");
        }

        System.out.print("Ma sach: ");
        String ma = sc.nextLine();
        System.out.print("Tieu de: ");
        String tieuDe = sc.nextLine();
        System.out.print("Nam xuat ban: ");
        int namXB = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Don gia: ");
        double donGia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("So luong: ");
        int soLuong = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nha xuat ban: ");
        String nxb = sc.nextLine();

        if (loai == 1) {
            System.out.print("Tinh trang (moi/cu): ");
            String tinhTrang = sc.nextLine();
            ds.themSach(ma, tieuDe, namXB, donGia, soLuong, nxb, tinhTrang);
        } else {
            System.out.print("Thue: ");
            double thue = Double.parseDouble(sc.nextLine().trim());
            ds.themSach(ma, tieuDe, namXB, donGia, soLuong, nxb, thue);
        }
        System.out.println("Them sach thanh cong!");
    }

    private static void suaSachTheoMa(DSSach ds) throws Exception {
        System.out.print("Nhap ma sach can sua: ");
        String ma = sc.nextLine();
        Sach s = ds.timSachTheoMa(ma);
        if (s == null) {
            throw new Exception("Khong tim thay sach co ma: " + ma);
        }
        System.out.println("Thong tin hien tai: " + s);

        System.out.print("Tieu de moi: ");
        String tieuDe = sc.nextLine();
        System.out.print("Nam xuat ban moi: ");
        int namXB = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Don gia moi: ");
        double donGia = Double.parseDouble(sc.nextLine().trim());
        System.out.print("So luong moi: ");
        int soLuong = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nha xuat ban moi: ");
        String nxb = sc.nextLine();

        String rieng;
        if (s instanceof SachGiaoKhoa) {
            System.out.print("Tinh trang moi (moi/cu): ");
            rieng = sc.nextLine();
        } else {
            System.out.print("Thue moi: ");
            rieng = sc.nextLine();
        }
        ds.suaSach(ma, tieuDe, namXB, donGia, soLuong, nxb, rieng);
        System.out.println("Cap nhat thanh cong!");
    }

    private static void xoaSachTheoMa(DSSach ds) throws Exception {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();
        ds.xoaSach(ma);
        System.out.println("Da xoa sach co ma: " + ma);
    }

    private static void timKiemSach(DSSach ds) throws Exception {
        System.out.print("Tim theo (1. Ma sach, 2. Tieu de): ");
        int kieu = Integer.parseInt(sc.nextLine().trim());
        if (kieu == 1) {
            System.out.print("Nhap ma sach: ");
            String ma = sc.nextLine();
            Sach s = ds.timSachTheoMa(ma);
            if (s == null) {
                throw new Exception("Khong tim thay sach co ma: " + ma);
            }
            System.out.println(s);
        } else if (kieu == 2) {
            System.out.print("Nhap tu khoa tieu de: ");
            String tuKhoa = sc.nextLine();
            ArrayList<Sach> kq = ds.timSachTheoTieuDe(tuKhoa);
            if (kq.isEmpty()) {
                throw new Exception("Khong tim thay sach co tieu de chua: " + tuKhoa);
            }
            for (Sach s : kq) {
                System.out.println(s);
            }
        } else {
            throw new IllegalArgumentException("Chi duoc chon 1 hoac 2!");
        }
    }
}
