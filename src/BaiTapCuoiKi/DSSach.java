package BaiTapCuoiKi;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    // Them sach (kiem tra trung ma)
    public void themSach(Sach s) {
        if (s == null) {
            throw new IllegalArgumentException("Doi tuong sach khong duoc null!");
        }
        if (timSachTheoMa(s.getMaSach()) != null) {
            throw new IllegalArgumentException("Ma sach da ton tai: " + s.getMaSach());
        }
        danhSach.add(s);
    }

    // Nap chong: them sach giao khoa
    public void themSach(String maSach, String tieuDe, int namXuatBan,
            double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        themSach(new SachGiaoKhoa(maSach, tieuDe, namXuatBan, donGia, soLuong, nhaXuatBan, tinhTrang));
    }

    // Nap chong: them sach tham khao
    public void themSach(String maSach, String tieuDe, int namXuatBan,
            double donGia, int soLuong, String nhaXuatBan, double thue) {
        themSach(new SachThamKhao(maSach, tieuDe, namXuatBan, donGia, soLuong, nhaXuatBan, thue));
    }

    // Tim sach theo ma (khong phan biet hoa thuong)
    public Sach timSachTheoMa(String maSach) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        return null;
    }

    // Tim sach theo tu khoa trong tieu de
    public ArrayList<Sach> timSachTheoTieuDe(String tuKhoa) {
        ArrayList<Sach> ketQua = new ArrayList<>();
        String key = tuKhoa.trim().toLowerCase();
        for (Sach s : danhSach) {
            if (s.getTieuDe().toLowerCase().contains(key)) {
                ketQua.add(s);
            }
        }
        return ketQua;
    }

    // Sua thong tin sach theo ma
    public void suaSach(String maSach, String tieuDeMoi, int namXBMoi,
            double donGiaMoi, int soLuongMoi, String nxbMoi, String thuocTinhRieng) throws Exception {
        Sach s = timSachTheoMa(maSach);
        if (s == null) {
            throw new Exception("Khong tim thay sach co ma: " + maSach);
        }
        // Tao thu doi tuong moi de kiem tra het du lieu truoc khi sua
        if (s instanceof SachGiaoKhoa) {
            new SachGiaoKhoa(maSach, tieuDeMoi, namXBMoi, donGiaMoi, soLuongMoi, nxbMoi, thuocTinhRieng);
        } else {
            new SachThamKhao(maSach, tieuDeMoi, namXBMoi, donGiaMoi, soLuongMoi, nxbMoi,
                    Double.parseDouble(thuocTinhRieng));
        }
        s.setTieuDe(tieuDeMoi);
        s.setNamXuatBan(namXBMoi);
        s.setDonGia(donGiaMoi);
        s.setSoLuong(soLuongMoi);
        s.setNhaXuatBan(nxbMoi);
        if (s instanceof SachGiaoKhoa) {
            ((SachGiaoKhoa) s).setTinhTrang(thuocTinhRieng);
        } else if (s instanceof SachThamKhao) {
            ((SachThamKhao) s).setThue(Double.parseDouble(thuocTinhRieng));
        }
    }

    // Xoa sach theo ma (nem ngoai le neu khong tim thay)
    public void xoaSach(String maSach) throws Exception {
        Sach s = timSachTheoMa(maSach);
        if (s == null) {
            throw new Exception("Khong tim thay sach co ma: " + maSach);
        }
        danhSach.remove(s);
    }

    // Hien thi danh sach sach (da hinh: goi toString() cua tung lop con)
    public void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach dang trong.");
            return;
        }
        for (Sach s : danhSach) {
            System.out.println(s);
        }
    }

    // Tong tien tat ca sach (da hinh)
    public double tinhTongTien() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    // Thong ke tong so cuon va tong tien theo tung loai
    public void thongKe() {
        int demSGK = 0, demSTK = 0;
        double tongSGK = 0, tongSTK = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                demSGK++;
                tongSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                demSTK++;
                tongSTK += s.tinhThanhTien();
            }
        }
        System.out.println("Sach giao khoa: " + demSGK + " dau sach, tong tien: "
                + String.format("%,.0f", tongSGK));
        System.out.println("Sach tham khao: " + demSTK + " dau sach, tong tien: "
                + String.format("%,.0f", tongSTK));
        System.out.println("Tong tien tat ca sach: "
                + String.format("%,.0f", tinhTongTien()));
    }

    // Tinh trung binh don gia sach tham khao
    public double trungBinhDonGiaSTK() throws Exception {
        int dem = 0;
        double tongDonGia = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new Exception("Khong co sach tham khao nao de tinh trung binh don gia!");
        }
        return tongDonGia / dem;
    }

    // Xuat sach giao khoa theo nha xuat ban
    public void xuatSGKTheoNXB(String nxb) {
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua NXB: " + nxb);
        }
    }

    // Ghi danh sach ra file bang FileWriter, BufferedWriter
    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    // Doc danh sach tu file bang FileReader, BufferedReader va kiem tra du lieu
    public void docFile(String tenFile) throws IOException {
        DSSach tam = new DSSach();
        int dongHopLe = 0;
        int dongLoi = 0;
        int soDong = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                soDong++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length != 8) {
                    System.out.println("Dong " + soDong + " loi: sai so cot (can 8 cot).");
                    dongLoi++;
                    continue;
                }
                try {
                    String loai = parts[0].trim().toUpperCase();
                    String ma = parts[1].trim();
                    String tieuDe = parts[2].trim();
                    int namXB = Integer.parseInt(parts[3].trim());
                    double donGia = Double.parseDouble(parts[4].trim());
                    int soLuong = Integer.parseInt(parts[5].trim());
                    String nxb = parts[6].trim();
                    String rieng = parts[7].trim();

                    if (loai.equals("SGK")) {
                        tam.themSach(new SachGiaoKhoa(ma, tieuDe, namXB, donGia, soLuong, nxb, rieng));
                    } else if (loai.equals("STK")) {
                        tam.themSach(new SachThamKhao(ma, tieuDe, namXB, donGia, soLuong, nxb,
                                Double.parseDouble(rieng)));
                    } else {
                        throw new IllegalArgumentException("loai sach khong hop le: " + loai);
                    }
                    dongHopLe++;
                } catch (IllegalArgumentException e) {
                    System.out.println("Dong " + soDong + " loi du lieu: " + e.getMessage());
                    dongLoi++;
                }
            }
        }

        danhSach = tam.danhSach;
        System.out.println("Doc file xong: " + dongHopLe + " dong hop le, " + dongLoi + " dong loi da bo qua.");
    }
}
